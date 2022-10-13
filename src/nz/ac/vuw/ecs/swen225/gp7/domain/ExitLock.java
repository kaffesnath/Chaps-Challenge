package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * The exitlock only opens when the player has collected all the.
 * treasure in the level
 *
 * @author collinnath1
 */
public class ExitLock implements Cell {

  private int xpos;
  private int ypos;

  /**
   * Constructor for the Exitlock.
   *
   * @param y the position of the cell in the y co-ordinate
   * @param x the position of the cell in the x co-ordinate
   */
  public ExitLock(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    return board.countTreasure() == 0 && target instanceof Player;
  }

  @Override
  public Cell act(Board board) {
    board.playSound("Open");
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
    return "ExitLock";
  }

  public String toString() {
    return "L";
  }
}
