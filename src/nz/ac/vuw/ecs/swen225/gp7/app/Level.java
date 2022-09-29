package nz.ac.vuw.ecs.swen225.gp7.app;

import java.util.List;

import nz.ac.vuw.ecs.swen225.gp7.app.Model;
import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;

/**
 * record to create a level given the pieces
 * cells, game, on level complete, one level lost.
 * creates camera, model, controller
 * @author leona
 *
 */
public record Level(Board board, MenuController controller) {
	public static Level createLevel(Board board, Game game, Runnable complete, Runnable lost, int time) {
		//add variables aside from cells like what to do on level complete and level lost
		//set time to passed time
		//board.setNext(complete);
		//board.setLost(lost);
	    //board.setTime(time);
		return new Level(board, new MenuController(game));
	}
}
