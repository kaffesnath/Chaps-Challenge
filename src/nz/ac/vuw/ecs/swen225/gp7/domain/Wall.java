package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * The walls act as the boundary for the entities, they are not able to
 * move onto walls.
 *
 * @author collinnath1
 */
public class Wall implements Cell {

  private int xpos;
  private int ypos;

  /**
   * Constructor for the Wall.
   *
   * @param y the position of the cell in the y co-ordinate
   * @param x the position of the cell in the x co-ordinate
   */
  public Wall(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    target.setUnlockDirection(true);
    Cell previousPosition = board.getCells()[ypos 
                                             + (target.getDirection().getY() * -1)][xpos 
                                             + (target.getDirection().getX() * -1)];
    if (previousPosition instanceof Ice) {
      target.setDirection(Direction.None);
    }
    return false;
  }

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
    return "#";
  }

  @Override
  public String getType() {
    return "Wall";
  }
}
