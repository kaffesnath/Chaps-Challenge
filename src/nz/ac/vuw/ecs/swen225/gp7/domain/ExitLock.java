package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 
 * The exitlock only opens when the player has collected all the treasure in the level
 *
 */
public class ExitLock implements Cell{

	private int x;
	private int y;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 */
	public ExitLock(int y, int x) {
		this.x = x;
		this.y = y;
	}
	

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return board.countTreasure() == 0 && target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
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
		return "ExitLock";
	}

	public String toString() {
		return "L";
	}
}
