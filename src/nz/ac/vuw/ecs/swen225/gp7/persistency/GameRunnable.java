package nz.ac.vuw.ecs.swen225.gp7.persistency;

/**
 * An extension of runnable including extra methods, so that runnable can be written to xml.
 *
 * @author brian
 *
 */
public interface GameRunnable extends Runnable {
  
  public String type();
  
  public String path();
}
