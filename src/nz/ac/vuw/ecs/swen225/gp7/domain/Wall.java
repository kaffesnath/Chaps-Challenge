package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Wall implements Cell{

	private int x;
	private int y;
	final static int SIZE = 32;
	
	
	public Wall(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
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
}
