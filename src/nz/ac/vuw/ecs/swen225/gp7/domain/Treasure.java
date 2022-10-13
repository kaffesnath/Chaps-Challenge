package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * the treasure are able to be picked up, chap will need all the
 * treasure to pass the level.
 *
 * @author collinnath1
 */
public class Treasure implements Cell {

  private int xpos;
  private int ypos;

  /**
   * Constructor for the Treasure.
   *
   * @param y the position of the cell in the y co-ordinate
   * @param x the position of the cell in the x co-ordinate
   */
  public Treasure(int y, int x) {
    this.xpos = x;
    this.ypos = y;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    return target instanceof Player;
  }

  @Override
  public Cell act(Board board) {
    int uncollectedTreasure = board.countTreasure();
    board.addTreasure();
    board.setFreeCell(this);
    
    // Post condition check
    assert uncollectedTreasure - 1 == board.countTreasure();
    assert board.getTotalTreasure() - board.getTreasureChest() == board.countTreasure();

    board.playSound("PickUp");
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
    return "Treasure";
  }

  public String toString() {
    return "T";
  }

}
