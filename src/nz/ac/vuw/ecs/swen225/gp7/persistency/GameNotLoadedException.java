package nz.ac.vuw.ecs.swen225.gp7.persistency;

/**
 * A custom exception for issues with loading files.
 *
 * @author brian
 *
 */
public class GameNotLoadedException extends Exception {
  public GameNotLoadedException(String message) {
    super(message);
  }
}
