package domain;


/**
 * 
 * Player class represents the chap playable character that is controlled by the user.
 * 
 * @author collinnath1
 *
 */
public class Player implements Entity{

	Direction direction;
	final int size = 32;
	
	@Override
	public void draw() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Boolean canMoveOn() {
		return false;
	
}
	@Override
	public void setDirection(Direction direction) {
		this.direction = direction;
	}
}
