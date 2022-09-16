package domain;

/**
 * 
 * Board manages the state of the board, it stores the cells of the level and defines the logic of the game
 * 
 * @author collinnath1
 *
 */
public class Board {

	//number of treasure collected
	private int treasureChest = 0;
	
	private Cell[][] cells;
	
	/**
	 * Board Constructor		
	 */
	public Board(){
		
		
		//add each of the cells of the board e.g. Cell[1][1] = new Cell();
		cells[0][0] = new Player();
	}
	
	/**
	 * Method to draw all the cells in the board.
	 */
	public void drawAll() {
		for(int i = 0;i<cells.length; i++) {
			for(int j = 0; j<cells[i].length;j++) {
				cells[i][j].draw();
			}
		}
	}
}
