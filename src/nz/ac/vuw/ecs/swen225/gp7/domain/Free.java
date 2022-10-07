package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Free implements Cell{
	private int x;
	private int y;
	
	public Free(int y, int x) {
		this.x = x;
		this.y = y;
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		target.setUnlockDirection(true);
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
