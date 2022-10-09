package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * @author collinnath1
 *	
 *	Enum of directions that the entities can move to
 *
 */
public enum Direction {
	/**
	 * No direction where entity is stationary 
	 */
	None(0,0, "None"),
	/**
	 * Entity moves in upwards direction
	 */
	Up(0,-1, "Up"),
	/**
	 * Entity moves in the right direction
	 */
	Right(+1,0, "Right"),
	/**
	 * Entity moves in the downwards direction
	 */
	Down(0,+1, "Down"),
	/**
	 * Entity moves in the left direction
	 */
	Left(-1,0, "Left");
	
	private int x;
	private int y;
	private final String text;
	
	Direction up(){return Up;}
	Direction right(){return Right;}
	Direction down(){return Down;}
	Direction left(){return Left;}
	/**
	 * @return the distance in the x position that this direction does
	 */
	public int getX() {return this.x;}
	/**
	 * @return the distance in the y position that this direction does
	 */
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

