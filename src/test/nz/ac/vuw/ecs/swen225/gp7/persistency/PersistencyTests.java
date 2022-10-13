package test.nz.ac.vuw.ecs.swen225.gp7.persistency;

import static org.junit.jupiter.api.Assertions.fail;

import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileFormatException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileManager;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileWritingException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotLoadedException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotSavedException;

import org.junit.Test;

/**
 * Unit testing for persistency module.
 *
 * @author brian
 *
 */
public class PersistencyTests {

  @Test public void loadTest1() {
    try {
      FileManager.loadLevel("src\\levels\\level1.xml", new Game());
    } catch (GameNotLoadedException | FileFormatException e) {
      fail("couldn't load level 1");
    } catch (Exception e) {
      // exception with how game is constructed which doesn't affect file loading
    } 
  }
  
  @Test public void loadTest2() {
    try {
      FileManager.loadLevel("src\\levels\\level2.xml", new Game());
    } catch (GameNotLoadedException | FileFormatException e) {
      fail("couldn't load level 2");
    } catch (Exception e) {
      // exception with how game is constructed which doesn't affect file loading
    } 
  }
  
  @Test public void loadTest3() {
    try {
      FileManager.loadLevel(
          "src\\test\\nz\\ac\\vuw\\ecs\\swen225\\gp7\\persistency\\badFile1.xml", new Game());
      fail("didn't catch missing close tag");
    } catch (FileFormatException e) { // should get this
    } catch (GameNotLoadedException e) {
      fail("couldn't find file");
    }
  }

  @Test public void loadTest4() {
    try {
      FileManager.loadLevel(
          "src\\test\\nz\\ac\\vuw\\ecs\\swen225\\gp7\\persistency\\badFile2.xml", new Game());
      fail("didn't catch missing close tag");
    } catch (FileFormatException e) { // should get this
    } catch (GameNotLoadedException e) {
      fail("couldn't find file");
    }
  }
  
  
  @Test public void writeTest1() {
    
    try {
      Level level = FileManager.loadLevel("src\\levels\\level1.xml", new Game());
      FileManager.saveGame("testsave", level);
    } catch (GameNotLoadedException | FileFormatException e) {
      fail("error reading");
    } catch (GameNotSavedException | FileWritingException e) {
      fail("error writing");
    }
  }
  

}