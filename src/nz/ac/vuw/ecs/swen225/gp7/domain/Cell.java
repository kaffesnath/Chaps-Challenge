package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Cell interface that defines a cell.
 * Cell is created with (y, x)
 *
 * @author collinnath1
 *
 */
public interface Cell {

  /**
   * Method to check whether entity is able to move onto this cell.
   *
   * @param board  - the board state
   * @param target - the entity that moves onto the cell
   * @return - boolean whether it is a valid move
   */
  public Boolean canMoveOn(Board board, Entity target);

  /**
   * Performs the action of this cell, doesn't cause the movement.
   *
   * @param board - represents the current board
   * @return the cell that the target moves onto
   */
  public Cell act(Board board);

  /**
   * Get the X Co-ordinate of the cell.
   *
   * @return int - the x co-ord of the cell
   */
  public int getX();

  /**
   * Get the Y Co-ordinate of the cell.
   *
   * @return int - the y co-ord of the cell
   */
  public int getY();

  /**
   * String representation of the cell.
   *
   * @return token representing this cell
   */
  public String toString();

  /**
   * Get the name of the Cell type.
   *
   * @return the class type of the cell
   */
  public String getType();

}
