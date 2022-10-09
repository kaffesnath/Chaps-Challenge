package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.util.Optional;

/**
 * @author collinnath1
 *
 *	Door acts like a wall until the player has a correct key
 *
 */
public class Door implements Cell{

	private Colour colour = null;
	private int x;
	private int y;
	
	/**
	 * 
	 * Constructor for Door
	 * 
	 * @param x - the x co-ord of the cell
	 * @param y - the y co-ord of the cell
	 * @param colour - Colour for this door
	 */
	public Door(int y, int x, Colour colour) {
		this.x = x;
		this.y = y;
		this.colour = colour;
	}
	

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		//find a key in the list with the same colour
		Optional<Key> key = board.getKeys().stream().filter(k -> k.getColour().equals(colour)).findFirst();
		//remove the key from the list
		board.getKeys().removeIf(x->x.equals(key.get()));
		
		//Post condition check
		assert(!board.getKeys().stream().anyMatch(x->x.equals(key.get())));	
		//check if there is a key and the target is the player
		return key.isPresent() && target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
		board.setFreeCell(this);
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
	 * String representation of the Door
	 * 
	 */
	public String toString() {
		return colour.toString();
	}

	@Override
	public String getType() {
		return colour.toString()+"_Door";
	}
	
	/**
	 * @return The colour neccessary to open this door
	 */
	public Colour getColour() {
		return this.colour;
	}

}
