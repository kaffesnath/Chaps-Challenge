package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 
 * Entity are cells that can move in directions and do actions
 *
 */
public interface Entity extends Cell{
	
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
	
	/**
	 * @return the previous cell that the entity was on
	 */
	Cell getPreviousCell();
	
	/**
	 * @return the direction that the entity is going
	 */
	Direction getDirection();
	
	/**
	 * @param y - set the position of the entity in the y
	 * @param x - set the position of the entity in the x
	 */
	void setPosition(int y, int x);
	
	/**
	 * @param locked set whether the entities direction is locked
	 */
	void setUnlockDirection(boolean locked);
	
}

