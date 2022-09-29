package nz.ac.vuw.ecs.swen225.gp7.app;

import java.util.List;

import nz.ac.vuw.ecs.swen225.gp7.app.Model;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;

/**
 * record to create a level given the pieces
 * cells, game, on level complete, one level lost.
 * creates camera, model, controller
 * @author leona
 *
 */
record Level(Model model, MenuController controller) {
	static Level createLevel(Cell[][] cells, Game game, List<Entity> e, Runnable complete, Runnable lost) {
		//new camera
	    var m = new Model(){
	        List<Entity> entities = e;
	        //public Camera camera(){ return c; }
	        public List<Entity> entities(){ return entities; }
	        public void remove(Entity e){ 
	          entities = entities.stream()
	            .filter(ei->!ei.equals(e))
	            .toList();
	        }
	        public Cell[][] cells(){ return cells; }
	        public void onGameOver(){ lost.run(); }
	        public void onNextLevel(){ complete.run(); }
	    };
		return new Level(m, new MenuController(game));
	}
}
