package domain;

public class Key implements Cell {

	private Colour colour = null;
	
	/**
	 * 
	 * Constructor for the Key class
	 * 
	 * @param colour - the colour of this key
	 */
	public Key(Colour colour){
		this.colour = colour;
	}
	
	
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public Boolean canMoveOn() {
		return true;
	}

}
