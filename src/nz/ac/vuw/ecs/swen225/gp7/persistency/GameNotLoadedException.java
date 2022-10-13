package nz.ac.vuw.ecs.swen225.gp7.persistency;

@SuppressWarnings("serial")
public class GameNotLoadedException extends Exception {
  public GameNotLoadedException(String message) {
    super(message);
  }
}
