package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * when the player reaches the exit cell it goes to the next level.
 *
 * @author collinnath1
 */
public class Exit implements Cell {

  private int xpos;
  private int ypos;

  /**
   * Constructor for the Exit.
   *
   * @param y the position of the cell in the y co-ordinate
   * @param x the position of the cell in the x co-ordinate
   */
  public Exit(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    return target instanceof Player;
  }

  @Override
  public Cell act(Board board) {
    board.playSound("Win");
    board.doNextLevel();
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
    return "Exit";
  }

  public String toString() {
    return "E";
  }

}
