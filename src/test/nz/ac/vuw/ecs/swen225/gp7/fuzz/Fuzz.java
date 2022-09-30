package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import nz.ac.vuw.ecs.swen225.gp7.app.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.SwingUtilities;

import org.junit.Test;
import java.awt.event.*;
import java.io.IOException;
import java.awt.Robot;

public class Fuzz {
    Random r = new Random();

    @Test public void test_1(){
        try {
            SwingUtilities.invokeLater(Game::new);
            List<Integer> keys = new ArrayList<>();
            keys = List.of(KeyEvent.VK_W,KeyEvent.VK_A ,KeyEvent.VK_S, KeyEvent.VK_D);
            Robot rb = new Robot();
            Thread.sleep(1000);
            rb.keyPress(KeyEvent.VK_CONTROL);
            rb.keyPress(KeyEvent.VK_1);
            Thread.sleep(50);
            rb.keyRelease(KeyEvent.VK_CONTROL);
            rb.keyRelease(KeyEvent.VK_1);
            Thread.sleep(1000);
            for (int i=0; i<150; i++) {
                Integer input = r.nextInt()*keys.size()-1;
                rb.keyPress(input);
                Thread.sleep(50);
                rb.keyRelease(input);
            }
        } catch (NullPointerException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalArgumentException e) {
            System.out.println("cock"+e);
            assert false;
        } catch (Exception e) {
            System.out.println(e);
            assert false;
        }
    }
}
