package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.ThreadLocalRandom;
import nz.ac.vuw.ecs.swen225.gp7.app.Main;
import org.junit.Test;

/**
 * Fuzz testing class.
 *
 * @author holdawmatt
 *
 */
public class Fuzz {
  // Only works in eclipse
  @Test public void test_1() {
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
      System.out.println("Exception in Level 1: " + e.getMessage() + e);
      assert false;
    }
  }

  @Test public void test_2() {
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
  }

  private void fuzzTest(int level) throws InterruptedException, AWTException {
    Main.main(null);
    int[] keys = new int[] { KeyEvent.VK_W, KeyEvent.VK_A, KeyEvent.VK_S, KeyEvent.VK_D };
    Robot rb = new Robot();
    Thread.sleep(500);
    rb.keyPress(KeyEvent.VK_CONTROL);
    rb.keyPress(level);
    rb.keyRelease(KeyEvent.VK_CONTROL);
    for (int i = 0; i < 1000; i++) {
      int key = ThreadLocalRandom.current().nextInt(0, keys.length);
      rb.keyPress(keys[key]);
      Thread.sleep(50);
      rb.keyRelease(keys[key]);
    }
  }
}
