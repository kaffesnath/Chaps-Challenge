package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.event.KeyEvent;
import nz.ac.vuw.ecs.swen225.gp7.domain.Direction;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;

/**
 * Controller class that handles the keys for movement and for control of the
 * game state in general e.g closing game, saving etc taken and modified from
 * Compact
 *
 * @param game object
 * @author leonard
 *
 */
public class GameController extends Keys {
  
  /**
   * contstructor for the controller for the game.
   *
   * @param game the game calling for a new controller
   * @param p the player obj of the current game
   */
  public GameController(Game game, Player p) {
    // player movement
    setAction(KeyEvent.VK_W, () -> p.setDirection(Direction.Up), 
        () -> p.setDirection(Direction.None));
    setAction(KeyEvent.VK_S, () -> p.setDirection(Direction.Down), 
        () -> p.setDirection(Direction.None));
    setAction(KeyEvent.VK_A, () -> p.setDirection(Direction.Left), 
        () -> p.setDirection(Direction.None));
    setAction(KeyEvent.VK_D, () -> p.setDirection(Direction.Right), 
        () -> p.setDirection(Direction.None));

    // control keys
    setControl(KeyEvent.VK_X, () -> game.handleControlKey(KeyEvent.VK_X), () -> {
    });
    setControl(KeyEvent.VK_S, () -> game.handleControlKey(KeyEvent.VK_S), () -> {
    });
    setControl(KeyEvent.VK_R, () -> game.handleControlKey(KeyEvent.VK_R), () -> {
    });
    setControl(KeyEvent.VK_1, () -> game.handleControlKey(KeyEvent.VK_1), () -> {
    });
    setControl(KeyEvent.VK_2, () -> game.handleControlKey(KeyEvent.VK_2), () -> {
    });

    // pausing and unpausing
    setAction(KeyEvent.VK_SPACE, () -> game.pause(), () -> {
    });
    setAction(KeyEvent.VK_ESCAPE, () -> game.unpause(), () -> {
    });
  }
}