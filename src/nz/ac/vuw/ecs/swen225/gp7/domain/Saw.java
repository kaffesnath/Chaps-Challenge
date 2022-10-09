package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * 
 * @author collinnath1
 * 
 * Saw is another actor, that moves across a single pane. If it comes into contact with the player it will cause game over
 *
 */
public class Saw implements Entity{

	private Direction direction = Direction.None;
	private int x;
	private int y;
	private Cell previousCell = null;
	private boolean directionUnlocked = true;
	private boolean vertical;
	private boolean toggle = true;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 * @param cell the previous cell that the saw starts on
	 * @param vertical whether the saw is facing vertical or horizontal
	 */
	public Saw(int y, int x, Cell cell, boolean vertical) {
		this.x = x;
		this.y = y;
		this.previousCell = cell;
		this.vertical = vertical;
		this.direction = vertical ? Direction.Up : Direction.Right;
	}
	
	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		//if the player tries to move onto the saw it causes game over
		if(target instanceof Player)board.doGameOver();
		return false;
	}

	@Override
	public Cell act(Board board) {
		//Check if the saw will need to change direction
		Cell nextCell = board.getCells()[this.y+direction.getY()][this.x+direction.getX()];
		if(nextCell != this && nextCell.canMoveOn(board, this) == false) {
			System.out.println("Toogle");
			System.out.println(nextCell.getType());
			toggle = !toggle;
		}
		//decide the direction depending on its vertical and toggle fields
		Direction direction = vertical ? (toggle ? Direction.Up : Direction.Down) : (toggle ? Direction.Right : Direction.Left);
		setDirection(direction);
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
		return "Saw";
	}

	@Override
	public void setDirection(Direction direction) {
		if(directionUnlocked)this.direction = direction;
	}

	@Override
	public void setPreviousCell(Cell cell) {
		this.previousCell = cell;
	}

	@Override
	public Cell getPreviousCell() {
		return this.previousCell;
	}

	@Override
	public Direction getDirection() {
		return this.direction;
	}

	@Override
	public void setPosition(int y, int x) {
		this.x = x;
		this.y = y;
	}

	@Override
	public void setUnlockDirection(boolean locked) {
		this.directionUnlocked = locked;
	}

	public String toString() {
		return "S";
	}
}
