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
  double replaySpeed;

  /**
   * Instantiates replayer which takes in the arraylist of pairs and the game.
   */

  public Replayer(ArrayList<AbstractMap.SimpleEntry<Integer, String>> moves, Game game) {
    this.moves = moves;
    replaySpeed = 1;
    this.game = game;

  }

  /**
   * Allows the user to run the game step by step. Every time the user hits the
   * button, app calls the step by step method which will run the next value in
   * the list.
   */


  /**
   * If isAutomatic is true, allows the user to run the game back automatically App calls this method
   * once, and if they adjust the replay speed using setReplaySpeed, it will be
   * altered accordingly.
   */

  public void stepByStep(int steps, boolean isAutomatic) {

    if (steps > moves.size()-1) {
      return;
    }

    String dir = moves.get(steps).getValue();

    game.replayStep(dir);
    game.getLevel().board().ping();
    if(isAutomatic) {
      try {
    	  //Calculation is the difference between the two directions being set is waiting multiplied by how many the ratio of ticks over a minut divided by the replay speed
        Thread.sleep(Math.round(((100 * ((moves.get(steps)
         .getKey()) - moves.get(steps - 1).getKey()))*(600/moves.size()) )/ replaySpeed));
       }
       catch (InterruptedException e) {
         return;
       } catch(IndexOutOfBoundsException e) {
    	   return;
       }
    }

  }

  /**
   * App calls this method with the selected replay speed from the user.
   */

  public void setReplaySpeed(double d) {
    replaySpeed = d;
  }


}
