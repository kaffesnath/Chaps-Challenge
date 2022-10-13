package nz.ac.vuw.ecs.swen225.gp7.persistency;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Pattern;
import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;

/**
 * Contains static methods for saving and loading games. Makes sure files
 * exist/are able to be created before creating Parsers and Writers.
 *
 * @author brian
 *
 */
public class FileManager {

  /**
   * Creates an object representing the state of a game from an xml file,
   * specified by the provided path.
   *
   * @param filepath the path to the xml file describing the game state
   * @return gameState an object representing the state of a game
   */
  public static Level loadLevel(String filepath, Game game)
      throws GameNotLoadedException, FileFormatException {
        
    // locate file, give sufficient errors if failure
    File file = new File(filepath);
    Parser parser = new Parser();
    try {
      Scanner scan = new Scanner(file);
      Level toReturn = parser.parseFile(scan, game);
      scan.close();
            
      return toReturn;
    } catch (FileNotFoundException e) {
      throw new GameNotLoadedException("Couldn't find file");
    }

  }

  /**
   * Writes a given game state into xml format, returning the path to the xml
   * file.
   *
   * @param level    the current state of the game to be saved
   * @param saveName the name of the file to write to, which will be created in
   *                 the "saves" folder
   * @return filepath the path to the saved file
   */
  public static String saveGame(String saveName, Level level)
      throws GameNotSavedException, FileWritingException {
    
    if (saveName == null || level == null) {
      throw new GameNotSavedException("must provide non-empty name and level");
    }

    // create a file in the saves folder with the specified name
    File file = new File("src\\saves\\" + saveName + ".xml");
    try {
      if (!file.createNewFile()) {
        throw new GameNotSavedException("file already exists");
      }
    } catch (IOException | SecurityException e) {
      throw new GameNotSavedException("issue creating file: " + e);
    }

    // create FileWriter for the file
    Writer writer = new Writer();
    try {
      FileWriter w = new FileWriter(file);
      writer.writeFile(w, level);
    } catch (IOException e) {
      throw new GameNotSavedException("couldn't create writer");
    }

    return file.getPath();

  }

  public static Pattern openTag(String tag) {
    return Pattern.compile(String.format("<%s>", tag));
  }

  public static Pattern closeTag(String tag) {
    return Pattern.compile(String.format("</%s>", tag));
  }

}
