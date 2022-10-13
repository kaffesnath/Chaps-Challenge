package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Entity are cells that can move in directions and do actions.
 *
 * @author collinnath1
 */
public interface Entity extends Cell {

  /**
   * Change the direction that this entity is facing.
   *
   * @param direction - the direction that the entity will now face
   */
  void setDirection(Direction direction);

  /**
   * Set the cell that the entity is current occupying so that it can be set back.
   * after
   *
   * @param cell - the cell that is under the player
   */
  void setPreviousCell(Cell cell);

  /**
   * Get the Cell that is under the player.
   *
   * @return the previous cell that the entity was on
   */
  Cell getPreviousCell();

  /**
   * Get the Direction of this entity.
   *
   * @return the direction that the entity is going
   */
  Direction getDirection();

  /**
   * Set the position of the Entity.
   *
   * @param y - set the position of the entity in the y
   * @param x - set the position of the entity in the x
   */
  void setPosition(int y, int x);

  /**
   * Toggle whether the direction is locked.
   *
   * @param locked set whether the entities direction is locked
   */
  void setUnlockDirection(boolean locked);

}
