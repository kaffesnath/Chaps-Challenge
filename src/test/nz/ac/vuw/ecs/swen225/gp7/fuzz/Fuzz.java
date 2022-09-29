package test.nz.ac.vuw.ecs.swen225.gp7.fuzz;

import nz.ac.vuw.ecs.swen225.gp7.app.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.Test;
import java.awt.event.*;
import java.io.IOException;

public class Fuzz {
    Random r = new Random();

    @Test public void test_1(){
        try {
            Game g = new Game();
            List<Integer> keys = new ArrayList<>();
            keys = List.of(KeyEvent.VK_W,KeyEvent.VK_A ,KeyEvent.VK_S, KeyEvent.VK_D); 
            for (int i=0; i<150; i++) {
                Integer input = r.nextInt()*keys.size()-1;
                g.keys.keyPressed(keys.get(input));
                Thread.sleep(50);
                g.keys.keyReleased(keys.get(input));
            }
        } catch (NullPointerException e) {
            System.out.println(e);
            assert false;
        } catch (IllegalArgumentException e) {
            System.out.println(e);
            assert false;
        } catch (IOException e) {
            System.out.println(e);
            assert false;
        } catch (Exception e) {
            System.out.println(e);
            assert false;
        }
        assert true;
    }
}
