package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
	
	private Optional<Entity> player = null;
	
	/**
	 * 
	 * Constructor for the board object, sets all the cells.
	 * 
	 * @param totalTreasure - the number of treasure on the board
	 * @param board - the array of cells to act as the board
	 * @param entities - a list of entities on the board
	 */
	public Board(int totalTreasure, Cell[][] board, List<Entity> entities, List<Key> keysCollected, int treasureCollected){
		cells = board;
		this.entities = entities;
		this.totalTreasure = totalTreasure;
		//add each of the cells of the board e.g. Cell[y][x] = new Cell(y, x);

		//Checking For Invalid Player
		player = entities.stream().filter(s-> s instanceof Player)
				.reduce((x, y) -> {throw new IllegalArgumentException("More th	an one player");});
		if(player.isEmpty())throw new IllegalArgumentException("Need a player");
		
		cells[getPlayer().getY()][getPlayer().getX()] = player.get();
	}

	/**
	 * 
	 * Return the player on the board
	 * 
	 * @return player optional
	 */
	public Player getPlayer() {
		return (Player) player.get();
	}
	
	/**
	 * adds a key to the list
	 * 
	 * @param key - the key to be added
	 */
	public void addKey(Key key) {keys.add(key);}
	
	/**
	 * 
	 * Get the list of keys on the board
	 * 
	 * @return current keys on board
	 */
	public List<Key> getKeys(){return keys;}
	
	
	/**
	 * 
	 * Method to set the Cell given to a Free Cell
	 * 
	 * @param cell - cell to be switched
	 */
	public void setFreeCell(Cell cell) {
		cells[cell.getY()][cell.getX()] = new Free(cell.getY(), cell.getX());
	}
	
	
	public void doGameOver() {
		 
	}
	
	public void doNextLevel() {
		 
	}
	
	/**
	 * 
	 * Apply a game movement to the board
	 * 
	 */
	public void ping() {
		entities.forEach(x->{
			//entity performs an action
			x.act(this);
			//get the next cell that the player is going to move onto
			Cell nextPosition = cells[x.getY()+x.getDirection().getY()][x.getX()+x.getDirection().getX()];
			//Pre-Condition Checks
			if(nextPosition == null)nextPosition = cells[x.getY()][x.getX()];
			try {
				if(nextPosition.canMoveOn(this, x) == false)throw new IllegalArgumentException("Player cannot move onto the "+nextPosition.getType()+" Cell");
			}
			catch(Exception e) {
				nextPosition = cells[x.getY()][x.getX()];
			}
			//perform action of the next cell
			nextPosition.act(this);
			//move cells on the board
			cells[x.getY()][x.getX()] = x.getPreviousCell();
			x.setPreviousCell(cells[nextPosition.getY()][nextPosition.getX()]); //set the previous cell to what is at the nextPosition
			x.setPosition(nextPosition.getY(), nextPosition.getX());
			cells[nextPosition.getY()][nextPosition.getX()] = x;
		});	
	}
	
	
	/**
	 * 
	 * create a representation of the board in string format
	 */
	public String toString() {
		String board = "";
		for(int i = 0; i<cells.length;i++) {
			for(int j = 0; j<cells[i].length; j++) {
				Cell cell = cells[i][j];
				if(cell!= null)board += cell;
				else board += " ";
			}
			board += "\n";
		}
		return board;
	}
	
	/**
	 * 
	 * Get the board of cells
	 * 
	 * @return cells - 2d array holding the cells for the board
	 */
	public Cell[][] getCells(){
		return this.cells;
	}
	
	/**
	 * 
	 * Return immutable copy of the entities list
	 * 
	 * @return copy of entities list
	 */
	public List<Entity> getEntities(){
		return List.copyOf(entities);
	}
	
}
