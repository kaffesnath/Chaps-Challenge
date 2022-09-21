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
	
	//list of keys collected 
	private List<Key> keys = new ArrayList<Key>();
	private List<Entity> entities;
	private Cell[][] cells;
	
	

	private int totalTreasure;
	//number of treasure collected
	private int treasureChest = 0;
	
	private Player player = null;
	
	/**
	 * 
	 * Constructor for the board object, sets all the cells.
	 * 
	 * @param totalTreasure - the number of treasure on the board
	 */
	public Board(int totalTreasure, int xSize, int ySize, List<Entity> entities){
		cells = new Cell[xSize][ySize];
		
		this.totalTreasure = totalTreasure;
		cells[0][0] = new Free(0, 0);
		//add each of the cells of the board e.g. Cell[1][1] = new Cell();
		cells[0][0] = new Player(0, 0, cells[0][0]);
		player = (Player) cells[0][0];
		
		cells[0][1] = new Key(0, 1, Colour.Red);
		cells[1][1] = new Key(1, 1, Colour.Blue);
		System.out.println(toString());
		cells[0][1].act(this);
		
		System.out.println("keys");
		System.out.println(keys);
		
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
	
	
	public void gameOver() {
		 
	}
	
	/**
	 * 
	 * Apply a game movement to the board
	 * 
	 */
	public void ping() {
		entities.forEach(x->{
			//get the next cell that the player is going to move onto
			Cell nextPosition = cells[x.getX()+x.getDirection().getX()][x.getY()+x.getDirection().getY()];
			if(nextPosition == null)return;
			if(nextPosition.canMoveOn(this) == false)throw new IllegalArgumentException("Player cannot move onto this Cell");
		});
		
		
	}
	
	
	/**
	 * 
	 * create a representation of the board in string format
	 */
	public String toString() {
		String board = "";
		for(int i = 0; i<cells.length;i++) {
			board += "|";
			for(int j = 0; j<cells[i].length; j++) {
				Cell cell = cells[i][j];
				if(cell!= null)board += cell +"|";
				else board += "   |";
			}
			board += "\n";
		}
		return board;
	}
	
	/**
	 * Test main for testing out the board
	 * 
	 * @param args
	 */
	public static void main(String[]args){
	    Board board = new Board(0, 2, 2, List.of());
	    System.out.println(board.toString());
	  }
	
}
