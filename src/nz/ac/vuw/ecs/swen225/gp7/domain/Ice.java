package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * The ice tile locks the entity in a direction until they leave the ice.
 *
 * @author collinnath1
 */
public class Ice implements Cell {

  private int xpos;
  private int ypos;

  /**
   * Constructor for the Ice Tile.
   *
   * @param y the position of the cell in the y co-ordinate
   * @param x the position of the cell in the x co-ordinate
   */
  public Ice(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    target.setUnlockDirection(false);
    // Check if the next cell is not an ice tile and stop the player from moving
    /*
    Cell nextPosition = board.getCells()[ypos 
                        + target.getDirection().getY()][xpos + target.getDirection().getX()];
    if (nextPosition instanceof Ice == false) {
      target.setUnlockDirection(true);
      target.setDirection(Direction.None);
    }
*/
    return true;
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

  @Override
  public String getType() {
    return "Ice";
  }

  public String toString() {
    return "i";
  }

}
