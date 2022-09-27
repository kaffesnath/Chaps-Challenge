package nz.ac.vuw.ecs.swen225.gp7.persistency;

public class FileManager {

	
	/**
	 * Creates an object representing the state of a game from an xml file, specified by the provided path.
	 * @param	filepath	the path to the xml file describing the game state
	 * @return	gameState	an object representing the state of a game
	 */
	public MockGameState loadGameState(String filepath) {
		// locate file, give sufficient errors if failure

		MockGameState toReturn = new MockGameState();
		
		// parse file - seperate Parser class?
			// nodes for different components of the file
				// gamedata
				// cell
				// specific kinds of cells
		
		// return a new game state object, using domain class/es
		return toReturn;

	}
	
	/**
	 * Writes a given game state into xml format, returning the path to the xml file.
	 * @param	gameState	the current state of the game to be saved
	 * @return	filepath	the path to the xml file describing the state of the given game
	 */
	public String saveGameState(MockGameState gameState) {
		// create a file at the specified location

		// write data to file, calling smaller methods
			// writeCell
			// writeGameData

		return "";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * Temporary class to test saving/loading gamestate objects. Will be replaced by class from domain.
	 * 
	 * @author brian
	 *
	 */
	class MockGameState{
		
	}
	
}
