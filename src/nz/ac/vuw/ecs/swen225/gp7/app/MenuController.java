package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.event.KeyEvent;
import java.util.HashMap;
/**
 * Controller class that handles the control of only the menu buttons
 * that control the saving/loading etc of the menu
 * taken and modified from Compact
 * @param game object
 * @author leona
 *
 */
class MenuController extends Keys{
  MenuController(Game game){
	  //in menu only control keys are needed and no player object exists yet
      setControl(KeyEvent.VK_X,() -> game.handleControlKey(KeyEvent.VK_X),() -> {});
      setControl(KeyEvent.VK_S,() -> game.handleControlKey(KeyEvent.VK_S),() -> {});
      setControl(KeyEvent.VK_R,() -> game.handleControlKey(KeyEvent.VK_R),() -> {});
      setControl(KeyEvent.VK_1,() -> game.handleControlKey(KeyEvent.VK_1),() -> {});
      setControl(KeyEvent.VK_2,() -> game.handleControlKey(KeyEvent.VK_2),() -> {});
      setControl(KeyEvent.VK_SPACE,() -> game.pause(),() -> {});
      setControl(KeyEvent.VK_ESCAPE,() -> game.unpause(),() -> {});
  }
}