package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Teleporter allows entities to move onto another that is set.
 *
 * @author collinnath1
 */
public class Teleporter implements Cell {

  private int xpos;
  private int ypos;

  private int destinationX;
  private int destinationY;

  /**
   * Constructor for the Teleporter.
   *
   * @param y            - the current position of the teleporter in the y index
   * @param x            - the current position of the teleporter in the x index
   * @param destinationY - the y position that the target will go to when an
   *                     action happens
   * @param destinationX - the x position that the target will go to when an
   *                     action happens
   */
  public Teleporter(int y, int x, int destinationY, int destinationX) {
    this.xpos = x;
    this.ypos = y;
    this.destinationX = destinationX;
    this.destinationY = destinationY;

  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    return true;
  }

  @Override
  public Cell act(Board board) {
    // pre-condition check
    Cell destination = board.getCells()[destinationY][destinationX];
    assert (destination.canMoveOn(board, new Player(destinationY, destinationX, destination)));

    return destination;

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
    return "Teleporter";
  }

  public String toString() {
    return "T";
  }
  
  /**
   * Get the Destination co-ordinate of the teleporter in the x.
   *
   * @return int - the destination x
   */
  public int getDesitinationX() {
    return this.destinationX;
  }
  
  /**
   * Get the Destination co-ordinate of the teleporter in the y.
   *
   * @return int - the destination y
   */
  public int getDestinationY() {
    return this.destinationY;
  }
  
}
