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
	 * @param xSize - the length of the board in the x direction
	 * @param ySize - the length of the board in the y direction
	 * @param entities - a list of entities on the board
	 */
	public Board(int totalTreasure, Cell[][] board, List<Entity> entities){
		cells = board;
		this.entities = entities;
		this.totalTreasure = totalTreasure;
		cells[0][0] = new Free(0, 0);
		//add each of the cells of the board e.g. Cell[y][x] = new Cell();
		cells[0][0] = new Player(0, 0, cells[0][0]);
		
		player = entities.stream().filter(s-> s instanceof Player)
				.reduce((x, y) -> {throw new IllegalArgumentException("More than one player");});
		
		if(player.isEmpty())throw new IllegalArgumentException("Need a player");
		cells[0][1] = new Key(1, 0, Colour.Red);
		cells[1][1] = new Key(1, 1, Colour.Blue);
		System.out.println(toString());
		
		//cells[0][1].act(this);
		
		cells[0][2] = new Key(2, 0, Colour.Blue);
		cells[2][0] = new Key(0, 2, Colour.Red);
		cells[0][3] = new Wall(3, 0);
		cells[1][2] = new Free(2, 1);
		cells[2][2] = new Door(2, 2, Colour.Blue);
		
		
		System.out.println("keys");
		System.out.println(keys);
		
		
	}

	public Player getPlayer() {
		return (Player) player.get();
	}
	
	/**
	 * adds a key to the list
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
		cells[cell.getY()][cell.getX()] = new Free(cell.getX(), cell.getY());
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
			//entity performs an action
			x.act(this);
			//get the next cell that the player is going to move onto
			Cell nextPosition = cells[x.getY()+x.getDirection().getY()][x.getX()+x.getDirection().getX()];
			if(nextPosition == null)return;
			if(nextPosition.canMoveOn(this, x) == false)throw new IllegalArgumentException("Player cannot move onto the "+nextPosition.getClass()+" Cell");
			
			//perform action of the next cell
			nextPosition.act(this);
			//move cells on the board
			cells[x.getY()][x.getX()] = x.getPreviousCell();
			x.setPreviousCell(cells[nextPosition.getY()][nextPosition.getX()]); //set the previous cell to what is at the nextPosition
			x.setPosition(nextPosition.getX(), nextPosition.getY());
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
	    Board board = new Board(0, new Cell[3][4], List.of(new Player(0,0, new Free(0, 0))));
	    System.out.println(board.toString());
	    
	    for(int i = 0; i < 2; i++) {
	    	board.ping();
	    	System.out.println(board.toString());
	    }
	    System.out.println(board.keys);
	    board.getPlayer().setDirection(Direction.Down);
	    board.ping();
    	System.out.println(board.toString());
    	board.ping();
    	System.out.println(board.toString());
    	board.getPlayer().setDirection(Direction.Up);
    	board.ping();
    	System.out.println(board.toString());
	  }
	
}
