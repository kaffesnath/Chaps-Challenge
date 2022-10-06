package nz.ac.vuw.ecs.swen225.gp7.domain;

public enum Direction {
	None(0,0, "None"),
	Up(0,-1, "Up"),
	Right(+1,0, "Right"),
	Down(0,+1, "Down"),
	Left(-1,0, "Left");
	
	private int x;
	private int y;
	private final String text;
	
	Direction up(){return Up;}
	Direction right(){return Right;}
	Direction down(){return Down;}
	Direction left(){return Left;}
	public int getX() {return this.x;}
	public int getY() {return this.y;}
	
	Direction(int x,int y, String text){ 
		this.x=x;
		this.y=y;
		this.text = text;
	}
	
	public String toString() {
        return text;
    }
	
	
}

