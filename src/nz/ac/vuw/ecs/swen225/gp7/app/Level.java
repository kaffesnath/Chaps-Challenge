package nz.ac.vuw.ecs.swen225.gp7.app;

import java.util.List;

import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameRunnable;

/**
 * record to create a level given the pieces cells, game, on level complete, one
 * level lost. creates camera, model, controller
 * 
 * @author leona
 *
 */
public class Level {
  Board board;
  GameController controller;
  GameRunnable complete;
  GameRunnable lost;
  int time;

  Level(Board board, GameController controller, GameRunnable complete, GameRunnable lost, int time) {
    this.board = board;
    this.controller = controller;
    this.complete = complete;
    this.lost = lost;
    this.time = time;
  }

  public static Level createLevel(Board board, Game game, GameRunnable complete, GameRunnable lost, int time) {
    // add variables aside from cells like what to do on level complete and level
    // lost
    // set time to passed time
    board.setNextLevel(complete);
    board.setGameOver(lost);
    return new Level(board, new GameController(game, board.getPlayer()), complete, lost, time);
  }

  // getters

  /**
   * getter for board
   */
  public Board board() {
    return board;
  }

  /**
   * getter for controller
   */
  public GameController controller() {
    return controller;
  }

  /**
   * getter for complete level runnable
   */
  public GameRunnable complete() {
    return complete;
  }

  /**
   * getter for lost level runnable
   */
  public GameRunnable lost() {
    return lost;
  }

  /**
   * getter for complete level runnable
   */
  public int time() {
    return time;
  }

}
