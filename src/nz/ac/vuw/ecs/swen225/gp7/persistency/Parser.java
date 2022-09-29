package nz.ac.vuw.ecs.swen225.gp7.persistency;

import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;


public class Parser {

    static Pattern detailPattern = Pattern.compile("\\(.*\\)");
    static Pattern actionPattern = Pattern.compile("menu|level");
    static Pattern entityPattern = Pattern.compile("player|actor");
    static Pattern cellPattern = Pattern.compile("[1-9]*(k[rgby]|d[rgby]|f|w|t|i\\([A-Za-z \\.]*\\)|l|e)");
    
    private Pattern openTag(String tag){
        return Pattern.compile(String.format("<%s>", tag));
    }
    private Pattern closeTag(String tag){
        return Pattern.compile(String.format("</%s>", tag));
    }

    private Runnable parseRunnable(Scanner scan, Game game, String tag){
        Runnable toReturn;
        scan.next(openTag(tag));
        String action = scan.next(actionPattern);
        if(action.equals("level")){
            String filepath = scan.next(detailPattern);
            toReturn = ()->game.setLevel(filepath);
        } else {
            toReturn = ()->game.menu();
        }
        return toReturn;
    }


    /*
     * Creates a Level object from an xml file
     * may have to pass in game if required for level constructor
     */
    private Level parseFile(Scanner scan, Game game){

        int time;
        Runnable win;
        Runnable lose;

        //String tag = scan.next(tagPattern);
        //String closeTag = scan.next(closeTagPattern(tag));

        scan.next(openTag("time"));
        time = scan.nextInt();
        scan.next(closeTag("time"));

        win = parseRunnable(scan, game, "win");
        lose = parseRunnable(scan, game, "lose");

        // create board
            // keys collected, treasure collected, total treasure
            // entities
            // cells
        Board board = parseBoard(scan);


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
    private Board parseBoard(Scanner scan){
        // keys collected
        // treasure collected
        // treasure total
            // just count as adding cells?
            // would be counted + collected

        // should also check keys left == doors left

        // entites list - use <entity> tag?

        // cells - <row> containing series of flags

        int keysCollected;
        int treasureCollected;
        HashMap<String, int[]> entities = new HashMap<String, int[]>();

        scan.next(openTag("collectabiles"));
        keysCollected = scan.nextInt();
        scan.next(",");
        treasureCollected = scan.nextInt();
        scan.next(closeTag("collectibles"));

        while(scan.hasNext(openTag("entity"))){
            scan.next(openTag("entity"));
            String type = scan.next(entityPattern);
            scan.next("(");
            int x = scan.nextInt();
            scan.next(",");
            int y = scan.nextInt();
            scan.next(")");
            int[] coords = {x, y};
            entities.put(type, coords);   
        }
        Cell[][] cells = parseCells(scan);


    }


    private Cell[][] parseCells(Scanner scan){
        // check that each row has same num entries (fill in at end if not?)
        while(scan.hasNext(openTag("row"))){
            parseRow(scan);
        }
    }

    private Cell[] parseRow(Scanner scan){
        scan.next(openTag("row"));
        while(scan.hasNext(cellPattern)){
            parseCell(scan);
        }
        scan.next(closeTag("row"));
    }
    
    private Cell parseCell(Scanner scan){
        // get token
            // if token is number
                // get next token, parse cell with that token n times
            // else if token is letter
                // parse cell with that token
            // else throw error
    }

}
