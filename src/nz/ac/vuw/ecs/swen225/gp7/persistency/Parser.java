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


    static Pattern openParen = Pattern.compile("(");
    static Pattern closeParen = Pattern.compile(")");
    static Pattern actionPattern = Pattern.compile("menu|level");
    static Pattern entityPattern = Pattern.compile("player|actor");
    static Pattern cellPattern = Pattern.compile("[1-9]*(k[rgby]|d[rgby]|f|w|t|i\\([A-Za-z \\.]*\\)|l|e)");
    static Pattern colourPattern = Pattern.compile("[rgby]");
    
    private Pattern openTag(String tag){
        return Pattern.compile(String.format("<%s>", tag));
    }

    private Pattern closeTag(String tag){
        return Pattern.compile(String.format("<\\%s>", tag));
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
            String action = scan.next(actionPattern);
            if(action.equals("level")){
                parsePattern(scan, openParen);
                String filepath = scan.next(Pattern.compile(".*\\)"));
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
        parsePattern(scan, openTag("root"));
        int time =  parseElement(scan, "time", ()->scan.nextInt());
        Runnable win = parseRunnable(scan, "win", game);
        Runnable lose = parseRunnable(scan, "lose", game);
        Board board = parseBoard(scan);
        parsePattern(scan, closeTag("root"));
        return Level.createLevel(board, game, win, lose, time);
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

        int treasureCollected = scan.nextInt();
        Integer totalTreasure = treasureCollected;

        HashMap<int[], String> entities = new HashMap<int[], String>();

        while(scan.hasNext(openTag("entity"))){
            scan.next(openTag("entity"));
            String type = scan.next(entityPattern);
            parsePattern(scan, openParen);
            int x = scan.nextInt();
            parsePattern(scan, Pattern.compile(","));
            int y = scan.nextInt();
            parsePattern(scan, closeParen);
            int[] coords = {x, y};
            entities.put(coords, type);   
        }

        Integer keyCount = 0;
        Integer doorCount = 0;
        Cell[][] cells = parseCells(scan, totalTreasure, keyCount, doorCount);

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

        return (Cell[][]) cells.toArray();

    }

    private Cell[] parseRow(Scanner scan, int y) throws FileFormatException{

        return parseElement(scan, "row", ()->{
            int x = 0;
            List<Cell> row = new ArrayList<Cell>();
            while(scan.hasNext(cellPattern)){
                int repeat = 1;
                if(scan.hasNextInt()){
                    repeat = scan.nextInt();
                }
                String flag = parsePattern(scan, cellPattern);
                for(int i = 0; i < repeat; i++){
                    row.add(constructCell(scan, flag, x, y));
                }
                x++;
            }
            return (Cell[]) row.toArray();
        });        
    }
    
    private Cell constructCell(Scanner scan, String flag, int x, int y) throws FileFormatException{
        switch(flag){
            case "f":
                return new Free(x, y);
            case "w":
                return new Wall(x, y);
            case "t":
                return new Treasure(x, y);
            case "e":
                return new Exit(x, y);
            case "l":
                return new ExitLock(x, y);
            case "i":
                parsePattern(scan, openParen);
                String text = parsePattern(scan, Pattern.compile(".*\\)"));
                text = text.substring(0, text.length() - 1);
                return new InfoField(x, y, text);
            case "k":
                return new Key(x, y, parseColour(scan));
            default:
                return new Door(x, y, parseColour(scan));
        }     
    }

    private Colour parseColour(Scanner scan) throws FileFormatException{
        return getColour(parsePattern(scan, Pattern.compile("[rgby]")));
    }

}

interface ElementSupplier<T>{
    public T get() throws FileFormatException;
}

class FileFormatException extends Exception{
    public FileFormatException(String msg){ super(msg); }
}
