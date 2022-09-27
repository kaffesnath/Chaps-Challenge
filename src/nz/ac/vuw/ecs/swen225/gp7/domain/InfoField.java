package nz.ac.vuw.ecs.swen225.gp7.domain;

public class InfoField implements Cell{
	private int x;
	private int y;
	private String infoText;
	final static int SIZE = 32;
	
	public InfoField(int x, int y, String text) {
		this.x = x;
		this.y = y;
		this.infoText = text;
	}
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return target instanceof Player;
	}

	@Override
	public void act(Board board) {
		// display help text to the user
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
		return "_I_";
	}
	
}
