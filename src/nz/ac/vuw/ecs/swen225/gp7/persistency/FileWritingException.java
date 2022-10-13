package nz.ac.vuw.ecs.swen225.gp7.persistency;

/**
 * A custom exception for issues with writing to xml.
 *
 * @author brian
 *
 */
public class FileWritingException extends Exception {
  public FileWritingException(String msg) {
    super(msg);
  }
}
