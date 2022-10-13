package nz.ac.vuw.ecs.swen225.gp7.persistency;

/**
 * A custom exception for issues with saving new files.
 *
 * @author brian
 *
 */
public class GameNotSavedException extends Exception {
  public GameNotSavedException(String message) {
    super(message);
  }
}
