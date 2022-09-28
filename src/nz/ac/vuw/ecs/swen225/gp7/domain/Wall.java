package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Wall implements Cell{

	private int x;
	private int y;
	
	
	public Wall(int x, int y) {
		this.x = x;
		this.y = y;
	}
	

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return false;
	}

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
		return "_#_";
	}


	@Override
	public String getType() {
		// TODO Auto-generated method stub
		return null;
	}
}
