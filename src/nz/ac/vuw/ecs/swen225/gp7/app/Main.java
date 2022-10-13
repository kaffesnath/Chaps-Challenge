package nz.ac.vuw.ecs.swen225.gp7.app;

import javax.swing.SwingUtilities;

/**
 * Main method to start the game invoked later 
 * for swing threads.
 *
 * @author leonard
 *
 */
public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(Game::new);
  }
}
