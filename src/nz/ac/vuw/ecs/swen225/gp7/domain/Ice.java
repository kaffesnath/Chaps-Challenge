package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Ice implements Cell{

	private int x;
	private int y;
	
	public Ice(int y, int x) {
		this.x = x;
		this.y = y;
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		target.setUnlockDirection(false);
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
