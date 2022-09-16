package domain;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * Board manages the state of the board, it stores the cells of the level and defines the logic of the game
 * 
 * @author collinnath1
 *
 */
public class Board {

	private int totalTreasure;
	//number of treasure collected
	private int treasureChest = 0;
	
	//list of keys collected 
	private List<Key> keys = new ArrayList<Key>();
	
	private Cell[][] cells;
	
	/**
	 * 
	 * Constructor for the board object, sets all the cells.
	 * 
	 * @param totalTreasure - the number of treasure on the board
	 */
	public Board(int totalTreasure){
		this.totalTreasure = totalTreasure;
		
		//add each of the cells of the board e.g. Cell[1][1] = new Cell();
		cells[0][0] = new Player(0, 0);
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
	
	/**
	 * adds a key to the list
	 * @param key - the key to be added
	 */
	public void addKey(Key key) {keys.add(key);}
	
	/**
	 * 
	 * Method to set the Cell given to a Free Cell
	 * 
	 * @param cell - cell to be switched
	 */
	public void setFreeCell(Cell cell) {
		cells[cell.getX()][cell.getY()] = new Free(cell.getX(), cell.getY());
	}
	
}
