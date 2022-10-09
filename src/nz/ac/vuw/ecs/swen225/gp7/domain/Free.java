package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 	
 * The free cell that the player can freely move onto
 *
 */
public class Free implements Cell{
	private int x;
	private int y;
	
	/**
	 * @param y - the y position of this cell
	 * @param x - the x position of this cell
	 */
	public Free(int y, int x) {
		this.x = x;
		this.y = y;
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		target.setUnlockDirection(true);
		target.setDirection(Direction.None);
		board.resetInfo();
		return true;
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

	public String toString() {
		return "_";
	}

	@Override
	public String getType() {
		return "Free";
	}
}
