package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * The free cell that the player can freely move onto.
 *
 * @author collinnath1
 */
public class Free implements Cell {
  private int xpos;
  private int ypos;

  /**
   * Constructor for Free Cell.
   *
   * @param y - the y position of this cell
   * @param x - the x position of this cell
   */
  public Free(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    target.setUnlockDirection(true);
    Cell previousPosition = target.getPreviousCell();
    System.out.println("current y: " +this.ypos);
    System.out.println("prev y: " + (ypos + (target.getDirection().getY() * -1)));
    System.out.println("Previous Tile: "+ previousPosition.getType());
    System.out.println("Previous player Tile: "+ target.getPreviousCell().getType());
    if (previousPosition instanceof Ice) {
      target.setDirection(Direction.None);
    }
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

  public String toString() {
    return "_";
  }

  @Override
  public String getType() {
    return "Free";
  }
}
