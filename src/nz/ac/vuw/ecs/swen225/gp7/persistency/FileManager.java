package nz.ac.vuw.ecs.swen225.gp7.persistency;

import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileManager {

	
	/**
	 * Creates an object representing the state of a game from an xml file, specified by the provided path.
	 * @param	filepath	the path to the xml file describing the game state
	 * @return	gameState	an object representing the state of a game
	 */
	public static Level loadLevel(String filepath, Game game) throws GameNotLoadedException, FileFormatException{
		// locate file, give sufficient errors if failure
		File file = new File(filepath);
		Parser parser = new Parser();
		try {
            Scanner scan = new Scanner(file);
			return parser.parseFile(scan, game);
        } catch(FileNotFoundException e) {
            throw new GameNotLoadedException("Couldn't find file");
        }

	}
	
	/**
	 * Writes a given game state into xml format, returning the path to the xml file.
	 * @param	gameState	the current state of the game to be saved
	 * @return	filepath	the path to the xml file describing the state of the given game
	 */
	public static String saveGame(String filepath, Level level) {
		// create a file at the specified location

		// write data to file, calling smaller methods
			// writeCell
			// writeGameData

		return "";
	}

}

class GameNotLoadedException extends Throwable{ 
	public GameNotLoadedException(String message){ super(message); }
}
class GameNotSavedException extends Throwable{
	public GameNotSavedException(String message){ super(message); }
}
