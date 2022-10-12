package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 
 * when the player reaches the exit cell it goes to the next level
 *
 */
public class Exit implements Cell{

	private int x;
	private int y;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 */
	public Exit(int y, int x) {
		this.x = x;
		this.y = y;
	}


	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
		board.doNextLevel();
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
		return "Exit";
	}

	public String toString() {
		return "E";
	}
	
}
