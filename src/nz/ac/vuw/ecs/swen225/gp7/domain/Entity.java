package nz.ac.vuw.ecs.swen225.gp7.domain;

import nz.ac.vuw.ecs.swen225.gp7.app.Direction;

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
	
	Cell getPreviousCell();
	
	Direction getDirection();
	
	void setPosition(int x, int y);
}

