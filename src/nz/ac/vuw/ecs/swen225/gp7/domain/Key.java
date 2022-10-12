package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 
 * The keys are used to unlock the doors with the same colours
 *
 */
public class Key implements Cell {

	private Colour colour = null;
	private int x;
	private int y;
	
	/**
	 * 
	 * Constructor for the Key class
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 * @param colour - the colour of this key
	 */
	public Key(int y, int x, Colour colour){
		this.colour = colour;
		this.x = x;
		this.y = y;
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return true && target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
		board.addKey(this);
		board.setFreeCell(this);
		board.playSound("pickup");
		
		//Post condition Check
		assert(board.getKeys().contains(this));
		return this;
	}

	@Override
	public int getX() {
		return x;
	}

	@Override
	public int getY() {
		return y;
	}
	
	/**
	 * 
	 * Getter for the key colour
	 * 
	 * @return Colour key's colour
	 */
	public Colour getColour() {
		return colour;
	}
	
	public String toString() {
		return colour.toString().toLowerCase();
	}

	@Override
	public String getType() {
		return colour.toString()+"_Key";
	}

}
