package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import nz.ac.vuw.ecs.swen225.gp7.app.*;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.junit.Test;
import java.awt.event.*;
import java.awt.Robot;

public class Fuzz {
    Random r = new Random();
    // Only works in eclipse
    @Test public void test_1(){
        try {
            Main.main(null);
            int[] keys = new int[]{KeyEvent.VK_W,KeyEvent.VK_A ,KeyEvent.VK_S, KeyEvent.VK_D};
            Robot rb = new Robot();
            Thread.sleep(500);
            rb.keyPress(KeyEvent.VK_CONTROL);
            rb.keyPress(KeyEvent.VK_1);
            rb.keyRelease(KeyEvent.VK_CONTROL);
            for (int i=0; i<1000; i++) {
                int key = ThreadLocalRandom.current().nextInt(0, keys.length);
                rb.keyPress(keys[key]);
                Thread.sleep(50);
                rb.keyRelease(keys[key]);
            }
        } catch (NullPointerException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalArgumentException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalStateException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
            assert false;
        }
    }

    @Test public void test_2() {
        try {
            Main.main(null);
            int[] keys = new int[]{KeyEvent.VK_W,KeyEvent.VK_A ,KeyEvent.VK_S, KeyEvent.VK_D};
            Robot rb = new Robot();
            Thread.sleep(500);
            rb.keyPress(KeyEvent.VK_CONTROL);
            rb.keyPress(KeyEvent.VK_2);
            rb.keyRelease(KeyEvent.VK_CONTROL);
            for (int i=0; i<1000; i++) {
                int key = ThreadLocalRandom.current().nextInt(0, keys.length);
                rb.keyPress(keys[key]);
                Thread.sleep(50);
                rb.keyRelease(keys[key]);
            }
        } catch (NullPointerException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalArgumentException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalStateException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
            assert false;
        }
    }
}
