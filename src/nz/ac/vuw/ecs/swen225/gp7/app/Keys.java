package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.SwingUtilities;

/**
 * class to handle the keyListener to allow for user input for the game taken
 * from Compact project.
 * 
 * @author leona
 *
 */

public class Keys implements KeyListener {
  private Map<Integer, Runnable> actionsPressed = new HashMap<>();
  private Map<Integer, Runnable> actionsReleased = new HashMap<>();
  private Map<Integer, Runnable> controlPressed = new HashMap<>();
  private Map<Integer, Runnable> controlReleased = new HashMap<>();

  public void setAction(int keyCode, Runnable onPressed, Runnable onReleased) {
    actionsPressed.put(keyCode, onPressed);
    actionsReleased.put(keyCode, onReleased);
  }

  public void setControl(int keyCode, Runnable onPressed, Runnable onReleased) {
    controlPressed.put(keyCode, onPressed);
    controlReleased.put(keyCode, onReleased);
  }

  public void keyTyped(KeyEvent e) {
  }

  public void keyPressed(KeyEvent e) {
    assert SwingUtilities.isEventDispatchThread();
    if (e.isControlDown()) {
      controlPressed.getOrDefault(e.getKeyCode(), () -> {
      }).run();
    } else {
      System.out.println("keycode:" + e.getKeyCode() + "VK:" + KeyEvent.VK_W);
      if (e.getKeyCode() == KeyEvent.VK_W) {
        System.out.println("Keyset: " + actionsPressed.keySet());
        // System.exit(0);
      }
      actionsPressed.getOrDefault(e.getKeyCode(), () -> {
      }).run();
    }
  }

  public void keyReleased(KeyEvent e) {
    assert SwingUtilities.isEventDispatchThread();
    if (e.isControlDown()) {
      controlReleased.getOrDefault(e.getKeyCode(), () -> {
      }).run();
    } else {
      actionsReleased.getOrDefault(e.getKeyCode(), () -> {
      }).run();
    }
  }

  /**
   * Handle key presses as integers used for replay and testing
   * 
   * @param e the integer value of that key
   */
  public void keyPressed(int e) {
    assert SwingUtilities.isEventDispatchThread();
    System.out.println("Keyset: " + actionsPressed.keySet());
    actionsPressed.getOrDefault(e, () -> {
      System.out.println("yo");
    }).run();
    // actionsPressed.getOrDefault(87,()->{System.out.println("boyo");}).run();
  }

  public void keyReleased(int e) {
    assert SwingUtilities.isEventDispatchThread();
    actionsReleased.getOrDefault(e, () -> {
    }).run();
  }
}
