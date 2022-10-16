package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.awt.AWTException;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;
import nz.ac.vuw.ecs.swen225.gp7.app.Game;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import org.junit.Test;

/**
 * Fuzz testing class.
 * Only works in eclipse editor.
 *
 * @author holdawmatt
 *
 */
public class Fuzz {

  /**
   * Fuzz unit test for level 1.
   */
  @Test
  public void test_1() {
    assertTimeoutPreemptively(Duration.ofSeconds(59), () -> {
      try {
        fuzzTest("level1.xml");
      } catch (NullPointerException e) {
        System.out.println("Null Pointer Exception in Level 1");
        assert false;
      } catch (IllegalArgumentException e) {
        System.out.println("Illegal Argument Exception in Level 1");
        assert false;
      } catch (NoSuchElementException e) {
        System.out.println("No Such Element Exception in Level 2");
        assert false;
      } catch (IllegalStateException e) {
        System.out.println("Illegal State Exception in Level 1");
        assert false;
      } catch (Exception e) {
        System.out.println("Exception in Level 1: " + e.getMessage() + " " + e);
        assert false;
      }
    });

  }

  /**
   * Fuzz unit test for level 2.
   */
  @Test
  public void test_2() {
    assertTimeoutPreemptively(Duration.ofSeconds(59), () -> {
      try {
        fuzzTest("level2.xml");
      } catch (NullPointerException e) {
        System.out.println("Null Pointer Exception in Level 2");
        assert false;
      } catch (IllegalArgumentException e) {
        System.out.println("Illegal Argument Exception in Level 2");
        assert false;
      } catch (IllegalStateException e) {
        System.out.println("Illegal State Exception in Level 2");
        assert false;
      } catch (NoSuchElementException e) {
        System.out.println("No Such Element Exception in Level 2");
        assert false;
      } catch (Exception e) {
        System.out.println("Exception in Level 2: " + e.getMessage() + e);
        assert false;
      }
    });
  }

  /**
   * Fuzz helper method for testing different levels of the game.
   *
   * @param level KeyEvent that represents the shortcut to start the desired level
   *              of the test
   * @throws InterruptedException Thread sleep error
   * @throws AWTException         Robot error
   */
  private void fuzzTest(String level) throws InterruptedException, AWTException {
    Game game = new Game();
    String startPath = System.getProperty("user.dir");
    String pathway = startPath + "/src/levels/" + level;
    Level levelobj = game.getLevel(pathway);
    levelobj = levelobj.createLevel(levelobj.board(), game, null, null, 0);
    int[] moveChances = new int[] { 25, 25, 25, 25 }; // W,A,S,D
    int[] keys = new int[] { KeyEvent.VK_W, KeyEvent.VK_A, KeyEvent.VK_S, KeyEvent.VK_D };
    ArrayDeque<Integer> prevMoves = new ArrayDeque<>();
    for (int i = 0; i < 600000; i++) {
      int key = getMove(moveChances, keys, prevMoves);
      prevMoves.add(keys[key]);
      levelobj.controller().keyPressed(keys[key]);
      levelobj.board().ping();
      levelobj.controller().keyReleased(keys[key]);
    }
    game = null;
  }

  /**
   * Method to generate a move for unit tests, method takes into account recent
   * moves and adds bias to certain directions to avoid getting stuck in corners.
   *
   * @param moveChances chance of each key being pushed, base is 25%
   * @param keys array of keys pushed
   * @param prevMoves queue of previous moves done by test
   * @return int representing key to input on next move
   */
  private int getMove(int[] moveChances, int[] keys, ArrayDeque<Integer> prevMoves) {
    if (prevMoves.size() == 30) {
      int distX = 0;
      int distY = 0;
      int len = prevMoves.size();
      for (int i = 0; i < len; i++) {
        int move = prevMoves.poll();
        if (move == keys[0]) {
          distY++;
        } else if (move == keys[1]) {
          distX--;
        } else if (move == keys[2]) {
          distY--;
        } else if (move == keys[3]) {
          distX++;
        }
      }
      moveChances[0] -= ((int) distY * 1.5);
      moveChances[1] += ((int) distX * 1.5);
      moveChances[2] += ((int) distY * 1.5);
      moveChances[3] -= ((int) distX * 1.5);
    }

    int rand = ThreadLocalRandom.current().nextInt(0, 100);
    if (moveChances[0] >= rand) {
      return 0;
    } else if (moveChances[0] + moveChances[1] >= rand) {
      return 1;
    } else if (moveChances[0] + moveChances[1] + moveChances[2] >= rand) {
      return 2;
    } else if (moveChances[0] + moveChances[1] + moveChances[2] + moveChances[3] >= rand) {
      return 3;
    } else {
      return ThreadLocalRandom.current().nextInt(0, keys.length);
    }

  }

}
