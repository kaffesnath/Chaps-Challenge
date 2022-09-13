package domain;

public interface Entity extends Cell{

	public enum Direction {
		LEFT, UP, RIGHT, DOWN 
	}
	
	void setDirection(Direction direction);
}
