package nz.ac.vuw.ecs.swen225.gp7.recorder;

import java.awt.Dimension;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;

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
    //game.pause();
    String dir = moves.get(steps-1).getValue();
    
    game.replayStep(dir);
    game.getLevel().board().ping();
    game.replayStep("None");
    
  }
      

  public void automatic(List<JButton> buttonList) {
  for(int i = 0; i <moves.size()-1; i ++) {
        
        
        buttonList.get(1).doClick();
        try {
          Thread.sleep(50) ;
          //Math.round((((moves.get(steps).getKey() - moves.get(steps-1).getKey()) * 
              //* replaySpeed)));
        } catch (InterruptedException e1) {
          e1.printStackTrace();
        }
      }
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

 // public void automatic() {
    
  //  stop = false;
    //game.pause();
    
      
  //  }
    //hile (
    //steps <= moves.size()-1) {
      //game.unpause();
     // String dir = moves.get(steps-1).getValue();
      
      //game.replayStep(dir);
      //game.getLevel().board().ping();
      
      //
      
      //game.unpause();
     
      
      
        
        //game.replayStep("None");
  //  System.out.println("badbitch");
  //  return;
  //    
  //  }
    
}
