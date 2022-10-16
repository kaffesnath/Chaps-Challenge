package nz.ac.vuw.ecs.swen225.gp7.app;

import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameRunnable;

/**
 * record to create a level given the pieces cells, game, on level complete, one
 * level lost. creates camera, model, controller
 *
 * @author leonard
 *
 */
public class Level {
  Board board;
  GameController controller;
  GameRunnable complete;
  GameRunnable lost;
  int time;

  Level(Board board, GameController controller, GameRunnable complete,
      GameRunnable lost, int time) {
    this.board = board;
    this.controller = controller;
    this.complete = complete;
    this.lost = lost;
    this.time = time;
  }

  /**
   * method to create a level given all the parameters.
   *
   * @param board    the 2d array
   * @param game     the game handler obj
   * @param complete what to do on level completed
   * @param lost     what to do on loss
   * @param time     what time to start at
   * @return the new level obj created from method
   */
  public static Level createLevel(Board board, Game game, 
      GameRunnable complete, GameRunnable lost, int time) {
    // add variables aside from cells like what to do on level complete and level
    // lost
    // set time to passed time
    board.setNextLevel(complete);
    board.setGameOver(lost);
    return new Level(board, new GameController(game, board.getPlayer()), complete, lost, time);
  }

  // getters

  /**
   * getter for board.
   *
   * @return Board obj
   */
  public Board board() {
    return board;
  }

  /**
   * getter for controller.
   *
   * @return controller obj that handles keys
   */
  public GameController controller() {
    return controller;
  }

  /**
   * getter for complete level runnable.
   *
   * @return complete runnable for level completing
   */
  public GameRunnable complete() {
    return complete;
  }

  /**
   * getter for lost level runnable.
   *
   * @return lost runnable for level lost
   */
  public GameRunnable lost() {
    return lost;
  }

  /**
   * getter for complete level runnable.
   *
   * @return time the time level starts at
   */
  public int time() {
    return time;
  }

}
