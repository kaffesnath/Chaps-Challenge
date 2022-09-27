package nz.ac.vuw.ecs.swen225.gp7.domain;

public class Treasure implements Cell{

	private int x;
	private int y;
	final static int SIZE = 32;
	
	public Treasure(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void act(Board board) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getX() {
		return x;
	}

	@Override
	public int getY() {
		return y;
	}

	
}
