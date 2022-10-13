package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.util.Optional;

/**
 * Door acts like a wall until the player has a correct key.
 *
 * @author collinnath1
 */
public class Door implements Cell {

  private Colour colour = null;
  private int xpos;
  private int ypos;

  /**
   * Constructor for Door.
   *
   * @param x      - the x co-ord of the cell
   * @param y      - the y co-ord of the cell
   * @param colour - Colour for this door
   */
  public Door(int y, int x, Colour colour) {
    this.xpos = x;
    this.ypos = y;
    this.colour = colour;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    target.setUnlockDirection(true);
    Cell previousPosition = target.getPreviousCell();
    if (previousPosition instanceof Ice) {
      target.setDirection(Direction.None);
    }
    
    // find a key in the list with the same colour
    Optional<Key> key = board.getKeys().stream()
        .filter(k -> k.getColour().equals(colour)).findFirst();
    // remove the key from the list
    board.getKeys().removeIf(x -> x.equals(key.get()));
    // Post condition check
    assert (!board.getKeys().stream().anyMatch(x -> x == key.get()));
    // check if there is a key and the target is the player
    return key.isPresent() && target instanceof Player;
  }

  @Override
  public Cell act(Board board) {
    board.setFreeCell(this);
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

  /**
   * String representation of the Door.
   * 
   */
  public String toString() {
    return colour.toString();
  }

  @Override
  public String getType() {
    return colour.toString() + "_Door";
  }

  /**
   * Get the colour of this door.
   *
   * @return The colour neccessary to open this door
   */
  public Colour getColour() {
    return this.colour;
  }

}
