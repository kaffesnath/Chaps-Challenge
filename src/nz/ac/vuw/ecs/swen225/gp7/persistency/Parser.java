package nz.ac.vuw.ecs.swen225.gp7.persistency;

import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Colour;
import nz.ac.vuw.ecs.swen225.gp7.domain.Door;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;
import nz.ac.vuw.ecs.swen225.gp7.domain.Exit;
import nz.ac.vuw.ecs.swen225.gp7.domain.ExitLock;
import nz.ac.vuw.ecs.swen225.gp7.domain.Free;
import nz.ac.vuw.ecs.swen225.gp7.domain.InfoField;
import nz.ac.vuw.ecs.swen225.gp7.domain.Key;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import nz.ac.vuw.ecs.swen225.gp7.domain.Treasure;
import nz.ac.vuw.ecs.swen225.gp7.domain.Wall;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.function.Supplier;
import java.util.regex.Pattern;


public class Parser {


    static Pattern openParen = Pattern.compile("\\(");
    static Pattern closeParen = Pattern.compile("\\)");
    static Pattern actionPattern = Pattern.compile("menu|level");
    static Pattern entityPattern = Pattern.compile("player|actor");
    //static Pattern cellPattern = Pattern.compile("[0-9]*(k[rgby]|d[rgby]|f|w|t|i\\([A-Za-z \\.]*\\)|l|e)");
    static Pattern cellPattern = Pattern.compile("[0-9krgbydfwtile]");
    static Pattern cellFlag = Pattern.compile("[fwtelkdi]");
    static Pattern colourPattern = Pattern.compile("[rgby]");
    
    private Pattern openTag(String tag){
        return Pattern.compile(String.format("<%s>", tag));
    }

    private Pattern closeTag(String tag){
        return Pattern.compile(String.format("</%s>", tag));
    }

    private Colour getColour(String col){
        switch(col){
            case "r":
                return Colour.Red;
            case "g":
                return Colour.Green;
            case "b":
                return Colour.Blue;
            default:
                return Colour.Yellow;
        }
    }

    private String parsePattern(Scanner scan, Pattern pattern) throws FileFormatException{
        try{
            return scan.next(pattern);
        } catch(InputMismatchException e){
            throw new FileFormatException("expected '" + pattern + "'");
        }
    }

    private <T> T parseElement(Scanner scan, String tag, ElementSupplier<T> s) throws FileFormatException{
        parsePattern(scan, openTag(tag));
        T toReturn = s.get();
        parsePattern(scan, closeTag(tag));
        return toReturn;
    }

    private Runnable parseRunnable(Scanner scan, String tag, Game game) throws FileFormatException{
        return parseElement(scan, tag, ()->{
            Runnable toReturn;
            String action = parsePattern(scan, actionPattern);
            if(action.equals("level")){
                String filepath = parsePattern(scan, Pattern.compile(".*"));
                final String path = filepath.substring(0, filepath.length() - 1);
                toReturn = ()->game.setLevel(path);
            } else {
                toReturn = ()->game.menu();
            }
            return toReturn;
        });        
    }

    /*
     * Creates a Level object from an xml file
     * @param scan      the scanner for the xml file
     * @param game      the Game object for the level to be loaded into
     */
    public Level parseFile(Scanner scan, Game game) throws FileFormatException{

        Level toReturn = parseElement(scan, "root", ()->{
            int time =  parseElement(scan, "time", ()->scan.nextInt());
            Runnable win = parseRunnable(scan, "win", game);
            Runnable lose = parseRunnable(scan, "lose", game);
            Board board = parseBoard(scan);
            return Level.createLevel(board, game, win, lose, time);
        });
        
        return toReturn;
        
    }

    /**
     * Gets data about board from xml file, including:
     *  keys collected
     *  treasure collected
     *  total treasure for level
     *  entities on board
     *  cells in grid
     * Then returns a new Board object with all this data
     * @param scan      scanner for xml file being read
     * @return  board   a board object constructed from information from an xml file
     */
    private Board parseBoard(Scanner scan) throws FileFormatException{

        List<Key> keys = new ArrayList<Key>();
        while(scan.hasNext(openTag("key"))){
            keys.add(new Key(-1, -1, parseElement(scan, "key", ()->{
                String colour = parsePattern(scan, colourPattern);
                return getColour(colour);
            })));
        }
        
        int treasureCollected = parseElement(scan, "treasure", ()->(scan.nextInt()));
        Integer totalTreasure = treasureCollected;

        HashMap<int[], String> entities = new HashMap<int[], String>();

        while(scan.hasNext(openTag("entity"))){
            parsePattern(scan, openTag("entity"));
            String type = parsePattern(scan, entityPattern);
            int x = scan.nextInt();
            int y = scan.nextInt();
            int[] coords = {x, y};
            entities.put(coords, type); 
            parsePattern(scan, closeTag("entity"));  
        }

        Integer keyCount = 0;
        Integer doorCount = 0;
        Cell[][] cells = parseElement(scan, "cells", ()->parseCells(scan, totalTreasure, keyCount, doorCount));

        List<Entity> constructedEntities = new ArrayList<Entity>();
        for(int[] coords : entities.keySet()){
            int x = coords[0];
            int y = coords[1];

            Entity entity;
            String type = entities.get(coords);
            
            if(type.equals("player")){
                entity = new Player(x, y, cells[x][y]);
            } else {
                entity = new Player(x, y, cells[x][y]);
            }

            cells[coords[0]][coords[1]] = entity;
            constructedEntities.add(entity);
        }

        return new Board(totalTreasure, cells, constructedEntities, keys, treasureCollected );

    }

    private Cell[][] parseCells(Scanner scan, Integer t, Integer k, Integer d) throws FileFormatException{

        //checks
            // count treasure left, add to collected to get total
            // check remaining doors & keys are the same
        
        int y = 0;
        Cell[] row = parseRow(scan, y);        
        int gridWidth = row.length;
        List<Cell[]> cells = new ArrayList<Cell[]>();
        cells.add(row);
        y++;
    
        while(scan.hasNext(openTag("row"))){
            row = parseRow(scan, y);
            if(row.length != gridWidth){
                throw new FileFormatException("inconsistent row lengths");
            }
            cells.add(row);
            y++;
        }

        Cell[][] cellMatrix = new Cell[cells.size()][cells.get(0).length];

         for(int i = 0; i < cells.size(); i++){
            cellMatrix[i] = cells.get(i);
        }

        return cellMatrix;

    }

    private Cell[] parseRow(Scanner scan, int y) throws FileFormatException{

        return parseElement(scan, "row", ()->{
            int x = 0;
            List<Cell> row = new ArrayList<Cell>();
            while(!scan.hasNext(closeTag("row"))){
                
                int repeat = 1;
                if(scan.hasNextInt()){
                    repeat = scan.nextInt();
                }
                String flag = parsePattern(scan, cellPattern);
                for(int i = 0; i < repeat; i++){
                    row.add(constructCell(scan, flag, x, y));
                    x++;
                }
            }

            Cell[] cellArray = new Cell[row.size()];

            for(int i = 0; i < row.size(); i++){
                cellArray[i] = row.get(i);
            }

            return cellArray;
        });        
    }
    
    private Cell constructCell(Scanner scan, String flag, int x, int y) throws FileFormatException{

        Cell toReturn;
        switch(flag){
            case "f":
            toReturn = new Free(y, x);
            break;
            case "w":
            toReturn = new Wall(y, x);
            break;
            case "t":
            toReturn = new Treasure(y, x);
            break;
            case "e":
            toReturn = new Exit(y, x);
            break;
            case "l":
            toReturn = new ExitLock(y, x);
            break;
            case "i":
                toReturn = new InfoField(y, x, "");
                break;
            case "k":
            toReturn = new Key(y, x, parseColour(scan));
            break;
            default:
            toReturn = new Door(y, x, parseColour(scan));
            break;
        }     
        return toReturn;
    }

    private Colour parseColour(Scanner scan) throws FileFormatException{
        return getColour(parsePattern(scan, Pattern.compile("[rgby]")));
    }

}

interface ElementSupplier<T>{
    public T get() throws FileFormatException;
}

