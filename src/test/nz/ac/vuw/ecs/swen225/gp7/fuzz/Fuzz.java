package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadLocalRandom;
import nz.ac.vuw.ecs.swen225.gp7.app.Main;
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
        fuzzTest(KeyEvent.VK_1);
      } catch (NullPointerException e) {
        System.out.println("Null Pointer Exception in Level 1");
        assert false;
      } catch (IllegalArgumentException e) {
        System.out.println("Illegal Argument Exception in Level 1");
        assert false;
      } catch (IllegalStateException e) {
        System.out.println("Illegal State Exception in Level 1");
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
        fuzzTest(KeyEvent.VK_2);
      } catch (NullPointerException e) {
        System.out.println("Null Pointer Exception in Level 2");
        assert false;
      } catch (IllegalArgumentException e) {
        System.out.println("Illegal Argument Exception in Level 2");
        assert false;
      } catch (IllegalStateException e) {
        System.out.println("Illegal State Exception in Level 2");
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
  private void fuzzTest(int level) throws InterruptedException, AWTException {
    Main.main(null);
    int[] moveChances = new int[] { 25, 25, 25, 25 }; // W,A,S,D
    int[] keys = new int[] { KeyEvent.VK_W, KeyEvent.VK_A, KeyEvent.VK_S, KeyEvent.VK_D };
    ArrayDeque<Integer> prevMoves = new ArrayDeque<>();
    Robot rb = new Robot();
    Thread.sleep(500);
    rb.keyPress(KeyEvent.VK_CONTROL);
    rb.keyPress(level);
    rb.keyRelease(KeyEvent.VK_CONTROL);
    for (int i = 0; i < 550; i++) {
      int key = getMove(moveChances, keys, prevMoves);
      prevMoves.add(keys[key]);
      rb.keyPress(keys[key]);
      Thread.sleep(100);
      rb.keyRelease(keys[key]);
    }
    rb.keyPress(KeyEvent.VK_SPACE);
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
      moveChances[0] -= ((int)distY * 1.5);
      moveChances[1] += ((int)distX * 1.5);
      moveChances[2] += ((int)distY * 1.5);
      moveChances[3] -= ((int)distX * 1.5);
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
