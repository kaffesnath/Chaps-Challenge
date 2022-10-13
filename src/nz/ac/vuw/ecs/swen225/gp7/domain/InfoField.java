package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * The info tile gives hints to the player.
 *
 * @author collinnath1
 */
public class InfoField implements Cell {
  private int xpos;
  private int ypos;
  private String infoText;

  /**
   * Constructor for the Info Field Tile.
   *
   * @param y    the position of the cell in the y co-ordinate
   * @param x    the position of the cell in the x co-ordinate
   * @param text the text that is given to the user once
   */
  public InfoField(int y, int x, String text) {
    this.xpos = x;
    this.ypos = y;
    this.infoText = text;
  }

  @Override
  public Boolean canMoveOn(Board board, Entity target) {
    return target instanceof Player;
  }

  @Override
  public Cell act(Board board) {
    // display help text to the user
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
    return "I";
  }

  @Override
  public String getType() {
    return "InfoField";
  }

  /**
   * Get the text for this info tile.
   *
   * @return the info text on the cell
   */
  public String getInfoText() {
    return this.infoText;
  }

}
