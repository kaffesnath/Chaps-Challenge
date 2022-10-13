package nz.ac.vuw.ecs.swen225.gp7.persistency;

/**
 * A custom exception for issues with parsing xml file.
 *
 * @author brian
 *
 */
public class FileFormatException extends Exception {
  public FileFormatException(String msg) {
    super(msg);
  }
}
