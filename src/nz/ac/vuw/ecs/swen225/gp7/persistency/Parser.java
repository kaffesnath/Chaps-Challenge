package nz.ac.vuw.ecs.swen225.gp7.persistency;

import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;


public class Parser {

    static Pattern tagPattern = Pattern.compile("<[A-Za-z]+>");
    static Pattern celTypePattern = Pattern.compile("free|wall|<door>|<key>|");

    private static Pattern closeTagPattern(String tag){
        return Pattern.compile(String.format("</%s>", tag));
    }


    public static Board parseFile(Scanner scan){

        String tag = scan.next(tagPattern);
        if(tag.equals("")){}

        String closeTag = scan.next(closeTagPattern(tag));


        return new Board(0, 0, 0, new ArrayList<Entity>());
    }

    

    private static Cell parseCell(Scanner scan){

        String type = scan.next();
        return null;
    }

}
