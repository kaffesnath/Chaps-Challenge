package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 *
 * Teleporter allows entities to move onto another that is set
 *
 */
public class Teleporter implements Cell{

	private int x;
	private int y;
	
	private int destinationX;
	private int destinationY;
	
	/**
	 * @param y - the current position of the teleporter in the y index
	 * @param x - the current position of the teleporter in the x index
	 * @param destinationY - the y position that the target will go to when an action happens
	 * @param destinationX - the x position that the target will go to when an action happens
	 */
	public Teleporter(int y, int x, int destinationY, int destinationX) {
		this.x = x;
		this.y = y;
		this.destinationX = destinationX;
		this.destinationY = destinationY;
		
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return true;
	}

	@Override
	public Cell act(Board board) {
		//pre-condition check
		Cell destination = board.getCells()[destinationY][destinationX];
		assert(destination.canMoveOn(board, new Player(destinationY, destinationX, destination)));
				
		return destination;
		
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
		return "Teleporter";
	}

	public String toString() {
		return "T";
	}
}
