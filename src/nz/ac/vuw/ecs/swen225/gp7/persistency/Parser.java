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
import nz.ac.vuw.ecs.swen225.gp7.domain.Ice;
import nz.ac.vuw.ecs.swen225.gp7.domain.InfoField;
import nz.ac.vuw.ecs.swen225.gp7.domain.Key;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import nz.ac.vuw.ecs.swen225.gp7.domain.Saw;
import nz.ac.vuw.ecs.swen225.gp7.domain.Teleporter;
import nz.ac.vuw.ecs.swen225.gp7.domain.Treasure;
import nz.ac.vuw.ecs.swen225.gp7.domain.Wall;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Parser {

    static Pattern generalDelimiter = Pattern.compile("\\s+|(?<=[\\>\\(\\)])|(?=[\\<\\(\\)])");
    static Pattern parenDelimiter = Pattern.compile("(?<=[\\(\\)])|(?=[\\(\\)])");
    static Pattern openParen = Pattern.compile("\\(");
    static Pattern closeParen = Pattern.compile("\\)");
    static Pattern actionPattern = Pattern.compile("menu|level");
    static Pattern entityPattern = Pattern.compile("player|saw[vh]");
    static String cellRegex = "i|k[rgby]|d[rgby]|f|w|t|e|l|c|p";
    static Pattern cellPattern = Pattern.compile(cellRegex);
    static Pattern cellDelimiter = Pattern.compile("(?<=" + cellRegex + ")|(?=" + cellRegex + ")");
    static Pattern colourPattern = Pattern.compile("[rgby]");

    /**
     * Creates a Level object from an xml file
     * @param scan      the scanner for the xml file
     * @param game      the Game object for the level to be loaded into
     */
    public Level parseFile(Scanner scan, Game game) throws FileFormatException{

        scan.useDelimiter(generalDelimiter);

        return parseElement(scan, "root", ()->{
            int time =  parseElement(scan, "time", ()->scan.nextInt());
            GameRunnable win = parseRunnable(scan, "win", game);
            GameRunnable lose = parseRunnable(scan, "lose", game);
            Board board = parseElement(scan, "board", ()->parseBoard(scan));
            return Level.createLevel(board, game, win, lose, time);
        });
        
    }

    private GameRunnable parseRunnable(Scanner scan, String tag, Game game) throws FileFormatException{
        return parseElement(scan, tag, ()->{
            GameRunnable toReturn;
            String action = parsePattern(scan, actionPattern);
            if(action.equals("level")){
                String filepath = parseDetail(scan, Pattern.compile(".*"));
                toReturn = new GameRunnable(){
                    public void run(){ game.setLevel(filepath); }
                    public String type(){ return "level"; }
                    public String path(){ return filepath; }
                };
            } else {
                toReturn = new GameRunnable(){
                    public void run(){ game.menu(); }
                    public String type(){ return "menu"; }
                    public String path(){ return ""; }
                };
            }
            return toReturn;
        });        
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

        List<Integer> info = new ArrayList<Integer>(); // total treasure, doors, keys
        Cell[][] cells;
        List<Entity> constructedEntities = new ArrayList<Entity>();
        List<Key> keys = new ArrayList<Key>();
        int treasureCollected;
        
        // set up list to count different kinds of cells as they are constructed
        treasureCollected = parseElement(scan, "treasure", ()->(scan.nextInt()));
        info.add(treasureCollected);
        info.add( 0);
        info.add(0);

        // parse any keys player has in inventory
        while(scan.hasNext(FileManager.openTag("key"))){
            keys.add(new Key(-1, -1, parseElement(scan, "key", ()->{
                String colour = parsePattern(scan, colourPattern);
                return getColour(colour.charAt(0));
            })));
        }

        // store entity info in hashmap, to be properly constructed once cells have been parsed
        HashMap<int[], String> entities = new HashMap<int[], String>();

        while(scan.hasNext(FileManager.openTag("entity"))){

            parseElement(scan, "entity", ()->{
                String type = parsePattern(scan, entityPattern);
                int[] coords = new int[2];
                coords[0] = Integer.parseInt(parseDetail(scan, Pattern.compile("[0-9]+")));
                coords[1] = Integer.parseInt(parseDetail(scan, Pattern.compile("[0-9]+")));
                entities.put(coords, type);
                return null;
            });
               
        }

        cells = parseElement(scan, "cells", ()->parseCells(scan, info));

        // once cells have been parsed, can actually create entity objects containing references to cells
        
        for(int[] coords : entities.keySet()){

            int x = coords[0];
            int y = coords[1];
            Entity entity;
            String type = entities.get(coords);
            
            if(type.equals("player")){
                entity = new Player(y, x, cells[y][x]);
            } else {
                char direction = type.charAt(type.length() - 1);
                boolean d = direction == 'v';
                entity = new Saw(y, x, cells[y][x], d);
            }

            constructedEntities.add(entity);
        }

        return new Board(info.get(0), cells, constructedEntities, keys, treasureCollected );

    }

    /** Constructs a 2d Cell array from part of an xml file
     * 
     * @param scan                      scanner for the xml file
     * @param info                      list to keep track of counts of certain types of cells
     * @return cells                    the 2d array of Cells
     * @throws FileFormatException
     */
    private Cell[][] parseCells(Scanner scan, List<Integer> info) throws FileFormatException{
        
        List<Cell[]> cells = new ArrayList<Cell[]>();

        // get first row, and length which all other rows should match
        Cell[] row = parseElement(scan, "row", ()->parseRow(scan, info, 0));        
        int gridWidth = row.length;
        cells.add(row);
        int ri = 1;
    
        // parse all rows and store in arraylist, throwing error if any are different lengths
        while(scan.hasNext(FileManager.openTag("row"))){
            final int r = ri;
            row = parseElement(scan, "row", ()->parseRow(scan,info,  r));
            if(row.length != gridWidth){
                throw new FileFormatException("inconsistent row lengths");
            }
            cells.add(row);
            ri++;
        }

        if(info.get(1) != info.get(2)){
            throw new FileFormatException("different number of doors and keys");
        }

        // transform arraylist into 2d array
        Cell[][] cellMatrix = new Cell[cells.size()][gridWidth];
         for(int i = 0; i < cells.size(); i++){
            cellMatrix[i] = cells.get(i);
        }

        return cellMatrix;

    }

    /**
     * Parse a row of cells from an xml file
     * @param scan
     * @param ri
     * @return
     * @throws FileFormatException
     */
    private Cell[] parseRow(Scanner scan, List<Integer> info, int ri) throws FileFormatException{

        int ci = 0;
        List<Cell> row = new ArrayList<Cell>();
        while(!scan.hasNext(FileManager.closeTag("row"))){
            scan.useDelimiter(cellDelimiter);
            String cell = parsePattern(scan, cellPattern);
            row.add(parseCell(scan, info, cell, ri, ci));
            ci++;
            scan.useDelimiter(generalDelimiter);
        }

        // transform arraylist into array
        Cell[] cellArray = new Cell[row.size()];
        for(int i = 0; i < row.size(); i++){
            cellArray[i] = row.get(i);
        }

        return cellArray;
    }
    
    private Cell parseCell(Scanner scan, List<Integer> info, String cell, int ri, int ci) throws FileFormatException{

        char flag = cell.charAt(0);

        if(flag == 'f'){
            return new Free(ri, ci);
        } else if(flag == 'w'){
            return new Wall(ri, ci);
        } else if(flag == 't'){
            info.set(0, info.get(0) + 1);
            return new Treasure(ri, ci);
        } else if(flag == 'e'){
            return new Exit(ri, ci);
        } else if(flag == 'l'){
            return new ExitLock(ri, ci);
        } else if(flag == 'k'){
            info.set(2, info.get(2) + 1);
            return new Key(ri, ci, getColour(cell.charAt(1)));
        } else if(flag == 'd'){
            info.set(1, info.get(1) + 1);
            return new Door(ri, ci, getColour(cell.charAt(1)));
        } else if(flag == 'i'){
            String text = parseDetail(scan, Pattern.compile(".*"));
            return new InfoField(ri, ci, text);
        } else if(flag == 'c'){
            return new Ice(ri, ci);
        } else if(flag == 'p'){
            int x = Integer.parseInt(parseDetail(scan, Pattern.compile("[0-9]+")));
            int y = Integer.parseInt(parseDetail(scan, Pattern.compile("[0-9]+")));
            return new Teleporter(ri, ci, y, x);
        } else{
            throw new FileFormatException("expected cell");
        }

    }

    private <T> T parseElement(Scanner scan, String tag, ElementSupplier<T> s) throws FileFormatException{
        parsePattern(scan, FileManager.openTag(tag));
        T toReturn = s.get();
        parsePattern(scan, FileManager.closeTag(tag));
        return toReturn;
    }

    private String parsePattern(Scanner scan, Pattern pattern) throws FileFormatException{
        try{
            return scan.next(pattern);
        } catch(InputMismatchException e){
            throw new FileFormatException("expected '" + pattern + "'");
        }
    }

    private String parseDetail(Scanner scan, Pattern pattern) throws FileFormatException{
        scan.useDelimiter(parenDelimiter);
        parsePattern(scan, openParen);
        String toReturn = parsePattern(scan, pattern);
        scan.useDelimiter(generalDelimiter);
        parsePattern(scan, closeParen);

        System.out.println(toReturn);
        
        return toReturn;
    }

    

    // change to bimap in file manager?
    private Colour getColour(char col) throws FileFormatException{
        switch(col){
            case 'r':
                return Colour.Red;
            case 'g':
                return Colour.Green;
            case 'b':
                return Colour.Blue;
            case 'y':
                return Colour.Yellow;
            default:
                throw new FileFormatException("expected colour");
        }
    }

}

interface ElementSupplier<T>{
    public T get() throws FileFormatException;
}

