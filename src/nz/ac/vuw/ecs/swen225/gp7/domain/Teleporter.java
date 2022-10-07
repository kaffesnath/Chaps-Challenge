package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Teleporter implements Cell{

	private int x;
	private int y;
	
	private int destinationX;
	private int destinationY;
	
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
