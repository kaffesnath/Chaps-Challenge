package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Key implements Cell {

	private Colour colour = null;
	private int x;
	private int y;
	final static int SIZE = 32;
	/**
	 * 
	 * Constructor for the Key class
	 * 
	 * @param colour - the colour of this key
	 */
	public Key(int x, int y, Colour colour){
		this.colour = colour;
		this.x = x;
		this.y = y;
	}
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return true && target instanceof Player;
	}

	@Override
	public void act(Board board) {
		board.addKey(this);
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
		return colour.toString() + "K_";
	}

}
