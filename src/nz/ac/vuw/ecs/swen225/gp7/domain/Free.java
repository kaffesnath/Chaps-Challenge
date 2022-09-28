package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Free implements Cell{
	private int x;
	private int y;
	
	
	public Free(int x, int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return true;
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
		return "___";
	}

	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return "Free";
	}
}
