package domain;

public interface Cell {

	/**
	 * Method to draw the current Cell
	 */
	public void draw();
	
	/**
	 * Method to check whether entity is able to move onto this cell
	 * @return - boolean whether it is a valid move
	 */
	public Boolean canMoveOn();
}
