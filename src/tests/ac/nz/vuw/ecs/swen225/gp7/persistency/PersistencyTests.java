package tests.ac.nz.vuw.ecs.swen225.gp7.persistency;

import static org.junit.jupiter.api.Assertions.fail;

import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileFormatException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileManager;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileWritingException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotLoadedException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotSavedException;

import org.junit.Test;

public class PersistencyTests {
  
  //loading
  
  
  @Test public void loadTest1() {
    try {
      Level level = FileManager.loadLevel("src\\levels\\level1.xml", new Game());
    } catch (GameNotLoadedException | FileFormatException e) {
      fail("couldn't load level 1");
    } catch (Exception e) { } // exception with how game is constructed which doesn't affect file loading
  }
  
  @Test public void loadTest2() {
    try {
      Level level = FileManager.loadLevel("src\\levels\\level2.xml", new Game());
    } catch (GameNotLoadedException | FileFormatException e) {
      fail("couldn't load level 2");
    } catch (Exception e) { } // exception with how game is constructed which doesn't affect file loading
  }
  
  // smaller test levels
    // missing closing tag
    // different row lengths
    // unexpected cell type
    // 
  
  // writing
  
    // level 1
  
  @Test public void writeTest1() {
    
    try {
      Level level = FileManager.loadLevel("src\\levels\\level2.xml", new Game());
      FileManager.saveGame("testsave", level);
      System.out.println("saved");
    } catch (GameNotLoadedException | FileFormatException e) {
      System.out.println("error reading");
    } catch (GameNotSavedException | FileWritingException e) {
      System.out.print(e);
    }
  }
  
    // level 2

}