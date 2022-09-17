package domain;

public interface Entity extends Cell{

	public enum Direction {
		LEFT, UP, RIGHT, DOWN 
	}
	
	/**
	 * 
	 * Change the direction that this entity is facing
	 * 
	 * @param direction
	 */
	void setDirection(Direction direction);
	
	
	/**
	 * 
	 * Set the cell that the entity is current occupying so that it can be set back after
	 * 
	 * @param cell
	 */
	void setPreviousCell(Cell cell);
}
