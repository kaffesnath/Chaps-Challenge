package nz.ac.vuw.ecs.swen225.gp7.recorder;

import java.util.AbstractMap;
import java.util.ArrayList;

import nz.ac.vuw.ecs.swen225.gp7.app.*;
/**
 * Creates the replayer class.
 */

public class Replayer {
  ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> moves;
  Game game;
  int steps;
  double replaySpeed;
  boolean stop = false;
  /**
   * Instantiates replayer which takes in the arraylist of pairs and the game.
   */
  
  public Replayer(ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> moves, Game game) {
    this.moves = moves;
    steps = 0;
    replaySpeed = 1;
    this.game = game;

  }

  /**
   * Allows the user to run the game step by step. Every time the user hits the
   * button, app calls the step by step method which will run the next value in
   * the list.
   */

  public void stepByStep() {
    stop = true;
    if (steps > moves.size() - 2) {
      return;
    }
    steps++;
    System.out.println(moves.get(steps).getValue());

    Integer key = moves.get(steps).getValue();
    Keys keys = game.getKeys();
    keys.keyPressed(key);

    try {
      Thread.sleep(50);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    keys.keyReleased(key);
  }

  /**
   * App calls this method with the selected replay speed from the user.
   */

  public void setReplaySpeed(double d) {
    replaySpeed = d;
  }

  /**
   * Allows the user to run the game back automatically App calls this method
   * once, and if they adjust the replay speed using setReplaySpeed, it will be
   * altered accordingly.
   */

  public void automatic() {
    stop = false;
    Keys keys = game.getKeys();
    while (++steps < moves.size() && !stop) {

      Integer key = moves.get(steps).getValue();
      keys.keyPressed(key);
      try {
        Thread.sleep(Math.round(25 / replaySpeed));
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
      keys.keyReleased(key);
      try {
        Thread.sleep(Math.round((((moves.get(steps).getKey() - moves.get(steps - 1).getKey()) * 25) 
            / replaySpeed)));
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}
