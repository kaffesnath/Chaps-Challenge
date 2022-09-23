package domain;

import java.util.Optional;

public class Door implements Cell{

	private Colour colour = null;
	private int x;
	private int y;
	final static int SIZE = 32;
	
	public Door(int x, int y, Colour colour) {
		this.x = x;
		this.y = y;
		this.colour = colour;
	}
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		//find a key in the list with the same colour
		Optional<Key> key = board.getKeys().stream().filter(k -> k.getColour().equals(colour)).findFirst();
		//check if there is a key and the target is the player
		return key.isPresent() && target instanceof Player;
	}

	@Override
	public void act(Board board) {
		board.setFreeCell(this);
	}

	@Override
	public int getX() {
		return x;
	}

	@Override
	public int getY() {
		return y;
	}
	
	public String toString() {
		return colour+"D_";
	}

}
