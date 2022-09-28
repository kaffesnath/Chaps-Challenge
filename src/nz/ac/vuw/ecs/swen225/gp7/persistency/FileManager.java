package nz.ac.vuw.ecs.swen225.gp7.persistency;

import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileManager {

	
	/**
	 * Creates an object representing the state of a game from an xml file, specified by the provided path.
	 * @param	filepath	the path to the xml file describing the game state
	 * @return	gameState	an object representing the state of a game
	 */
	public static Board loadGame(String filepath) throws GameNotLoadedException{
		// locate file, give sufficient errors if failure
		File file = new File(filepath);
		System.out.println(file);
		try {
            Scanner scan = new Scanner(file);
			return Parser.parseFile(scan);
        } catch(FileNotFoundException e) {
            throw new GameNotLoadedException("Couldn't find file");
        }

	}
	
	/**
	 * Writes a given game state into xml format, returning the path to the xml file.
	 * @param	gameState	the current state of the game to be saved
	 * @return	filepath	the path to the xml file describing the state of the given game
	 */
	public static String saveGame(Board game) {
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
