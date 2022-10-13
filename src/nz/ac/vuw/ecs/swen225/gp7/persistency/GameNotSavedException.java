package nz.ac.vuw.ecs.swen225.gp7.persistency;

@SuppressWarnings("serial")
public class GameNotSavedException extends Exception {
  public GameNotSavedException(String message) {
    super(message);
  }
}
