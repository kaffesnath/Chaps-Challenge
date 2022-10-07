package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Exit implements Cell{

	private int x;
	private int y;
	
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
