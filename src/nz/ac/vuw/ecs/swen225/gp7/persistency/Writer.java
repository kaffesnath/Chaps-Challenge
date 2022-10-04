package nz.ac.vuw.ecs.swen225.gp7.persistency;

import java.io.FileWriter;
import java.io.IOException;

import nz.ac.vuw.ecs.swen225.gp7.app.Level;

public class Writer {
    
    public void writeFile(FileWriter writer, Level level) throws FileWritingException{
        try{
            writer.write("hello");
        } catch(IOException e){
            throw new FileWritingException("i/o error");
        }
    }

}
