package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * Enum representing the colour of keys and doors of the game.
 *
 * @author collinnath1
 *
 */
public enum Colour {
  /**
   * Red Colour for key and doors.
   */
  Red("R"),
  /**
   * Green Colour for key and doors.
   */
  Green("G"),
  /**
   * Yellow Colour for key and doors.
   */
  Yellow("Y"),
  /**
   * Blue Colour for key and doors.
   */
  Blue("B");

  private final String text;

  Colour(String string) {
    this.text = string;
  }

  public String toString() {
    return text;
  }
}
