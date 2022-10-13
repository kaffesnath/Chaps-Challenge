package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Saw is another actor, that moves across a single pane. If it comes
 * into contact with the player it will cause game over
 *
 * @author collinnath1
 * 
 *  
 *
 */
public class Saw implements Entity {

  private Direction direction = Direction.None;
  private int xpos;
  private int ypos;
  private Cell previousCell = null;
  private boolean directionUnlocked = true;
  private boolean vertical;
  private boolean toggle = true;

  /**
   * Constructor for the Saw.
   *
   * @param y        the position of the cell in the y co-ordinate
   * @param x        the position of the cell in the x co-ordinate
   * @param cell     the previous cell that the saw starts on
   * @param vertical whether the saw is facing vertical or horizontal
   */
  public Saw(int y, int x, Cell cell, boolean vertical) {
    this.xpos = x;
    this.ypos = y;
    this.previousCell = cell;
    this.vertical = vertical;
    this.direction = vertical ? Direction.Up : Direction.Right;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    // if the player tries to move onto the saw it causes game over
    if (target instanceof Player) {
      board.playSound("Lose");
      board.doGameOver();
    }
    return false;
  }

  @Override
  public Cell act(Board board) {
    // Check if the saw will need to change direction
    Cell nextCell = board.getCells()[this.ypos + direction.getY()][this.xpos + direction.getX()];
    if (nextCell != this && nextCell.canMoveOn(board, this) == false) {
      toggle = !toggle;
    }
    // decide the direction depending on its vertical and toggle fields
    Direction newDirection = vertical ? (toggle ? Direction.Up : Direction.Down)
        : (toggle ? Direction.Right : Direction.Left);
    setDirection(newDirection);
    return this;
  }

  @Override
  public int getX() {
    return xpos;
  }

  @Override
  public int getY() {
    return ypos;
  }

  @Override
  public String getType() {
    return "Saw";
  }

  @Override
  public void setDirection(Direction direction) {
    if (directionUnlocked) {
      this.direction = direction;
    }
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
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public void setUnlockDirection(boolean locked) {
    this.directionUnlocked = locked;
  }

  public String toString() {
    return "S";
  }
  
  /**
   * Get the orientation of the saw.
   *
   * @return boolean of orientation of this saw
   */
  public boolean getVertical() {
    return this.vertical;
  }
}
