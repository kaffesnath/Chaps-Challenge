package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 * 
 * The walls act as the boundary for the entities, they are not able to move onto walls
 *
 */
public class Wall implements Cell{

	private int x;
	private int y;
	
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 */
	public Wall(int y, int x) {
		this.x = x;
		this.y = y;
	}
	

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		target.setUnlockDirection(true);
		target.setDirection(Direction.None);
		return false;
	}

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
		return "#";
	}


	@Override
	public String getType() {
		return "Wall";
	}
}
