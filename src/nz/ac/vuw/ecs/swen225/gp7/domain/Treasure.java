package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 *
 *	the treasure are able to be picked up, chap will need all the treasure to pass the level
 *
 */
public class Treasure implements Cell{

	private int x;
	private int y;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 */
	public Treasure(int y, int x) {
		this.x = x;
		this.y = y;
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
		int uncollectedTreasure = board.countTreasure();
		board.addTreasure();
		board.setFreeCell(this);
		
		board.playSound("pickup");
		
		
		//Post condition check
		assert board.getTotalTreasure()-board.getTreasureChest() == board.countTreasure();
		assert uncollectedTreasure-1 == board.countTreasure();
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

	@Override
	public String getType() {
		return "Treasure";
	}

	public String toString() {
		return "T";
	}
	
}
