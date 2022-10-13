package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Player class represents the chap playable character that is controlled by the
 * user.
 *
 * @author collinnath1
 *
 */
public class Player implements Entity {

  private Direction direction = Direction.None;
  private int xpos;
  private int ypos;
  private Cell previousCell = null;
  private boolean directionUnlocked = true;

  /**
   * Constructor for the Player.
   *
   * @param y    the position of the cell in the y co-ordinate
   * @param x    the position of the cell in the x co-ordinate
   * @param cell the previous cell that the player is starting on
   */
  public Player(int y, int x, Cell cell) {
    this.xpos = x;
    this.ypos = y;
    this.previousCell = cell;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    // if the saw moves onto the player it causes game over
    if (target instanceof Player == false) {
      board.playSound("Lose");
      board.doGameOver();
    }
    return true;

  }

  @Override
  public void setDirection(Direction direction) {
    if (directionUnlocked) {
      this.direction = direction;
    }
  }

  @Override
  public Cell act(Board board) {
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

  public String toString() {
    return "P";
  }

  @Override
  public void setPreviousCell(Cell cell) {
    this.previousCell = cell;

  }

  @Override
  public Direction getDirection() {
    return direction;
  }

  @Override
  public Cell getPreviousCell() {
    return previousCell;
  }

  @Override
  public void setPosition(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public String getType() {
    return "Player";
  }

  @Override
  public void setUnlockDirection(boolean locked) {
    this.directionUnlocked = locked;
  }

}
