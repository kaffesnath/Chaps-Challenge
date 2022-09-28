package nz.ac.vuw.ecs.swen225.gp7.domain;

import nz.ac.vuw.ecs.swen225.gp7.app.Direction;

/**
 * 
 * Player class represents the chap playable character that is controlled by the user.
 * 
 * @author collinnath1
 *
 */
public class Player implements Entity{

	private Direction direction = Direction.Right;
	private int x;
	private int y;
	private Cell previousCell = null;
	
	public Player(int x, int y, Cell cell) {
		this.x = x;
		this.y = y;
		this.previousCell = cell;
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return true;
	
}
	@Override
	public void setDirection(Direction direction) {
		this.direction = direction;
	}
	
	@Override
	public void act(Board board) {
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
		return "_P_";
	}

	@Override
	public void setPreviousCell(Cell cell) {
		this.previousCell = cell;
		
	}

	@Override
	public Direction getDirection() {
		return direction;
	}

	@Override
	public Cell getPreviousCell() {
		return previousCell;
	}

	@Override
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return null;
	}
}
