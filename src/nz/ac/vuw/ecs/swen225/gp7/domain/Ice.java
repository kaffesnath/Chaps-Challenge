package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 *
 * The ice tile locks the entity in a direction until they leave the ice
 *
 */
public class Ice implements Cell{

	private int x;
	private int y;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 */
	public Ice(int y, int x) {
		this.x = x;
		this.y = y;
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		target.setUnlockDirection(false);
		//Check if the next cell is not an ice tile and stop the player from moving
		Cell nextPosition = board.getCells()[y+target.getDirection().getY()][x+target.getDirection().getX()];
		if(nextPosition instanceof Ice == false) {
			target.setUnlockDirection(true);
			target.setDirection(Direction.None);
		}
		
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

	@Override
	public String getType() {
		return "Ice";
	}
	
	public String toString() {
		return "i";
	}

}
