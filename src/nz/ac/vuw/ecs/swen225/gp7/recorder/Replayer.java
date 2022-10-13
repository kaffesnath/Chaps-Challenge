package nz.ac.vuw.ecs.swen225.gp7.recorder;

import java.util.AbstractMap;
import java.util.ArrayList;


import nz.ac.vuw.ecs.swen225.gp7.app.*;
/**
 * Creates the replayer class.
 */

public class Replayer {
  ArrayList<AbstractMap.SimpleEntry<Integer, String>> moves;
  Game game;
  int steps;
  double replaySpeed;
  boolean stop = false;
  /**
   * Instantiates replayer which takes in the arraylist of pairs and the game.
   */
  
  public Replayer(ArrayList<AbstractMap.SimpleEntry<Integer, String>> moves, Game game) {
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
    if (steps >= moves.size() - 1) {
      return;
    }
    steps++;    
    game.pause();
    String dir = moves.get(steps-1).getValue();
    
    game.replayStep(dir);
    game.getLevel().board().ping();
    game.replayStep("None");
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
    while (++steps < moves.size() && !stop) {

      String dir = moves.get(steps-1).getValue();
      
      game.replayStep(dir);
      game.getLevel().board().ping();
      game.replayStep("None");
      game.pause();
      
      //game.unpause();
     
        try {
          Thread.sleep((int) Math.round((((moves.get(steps).getKey() - moves.get(steps-1).getKey()) * 500) 
              / replaySpeed)));
        } catch (InterruptedException e) {
          // TODO Auto-generated catch block
          e.printStackTrace();
        }
      
    
      
    }
  }
}
