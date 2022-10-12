package nz.ac.vuw.ecs.swen225.gp7.recorder;

import java.util.AbstractMap;
import java.util.ArrayList;


import nz.ac.vuw.ecs.swen225.gp7.app.*;

public class Replayer {
	ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> moves;
	Game game;
	int steps;
	double replaySpeed;
	
	public Replayer(ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> moves) {
		this.moves = moves;
		steps = -1;
		replaySpeed = 1;
		
		
	}
	
	
	
	public void startGame(Game g) {
		this.game = g;
		game.loadGame("level_1.xml");
		
		
	}
	
	
	/**
	 * Allows the user to run the game step by step.
	 * Every time the user hits the button, app calls the step by step method which will run the next value in the list
	 */
	
	public void StepByStep() {
		steps++;
		Integer key = moves.get(steps).getValue();
		Keys keys = game.getKeys();
		
		keys.keyPressed(key);
		// TODO
		try {
			Thread.sleep((long) (0.5*(moves.get(steps).getKey() - moves.get(steps-1).getKey())));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        keys.keyReleased(key);

	}

	
	/**
	 * App calls this method with the selected replay speed from the user
	 */
	
	public void setReplaySpeed(double d) {
		replaySpeed = d;
	}
	
	/**
	 * Allows the user to run the game back automatically
	 * App calls this method once, and if they adjust the replay speed using setReplaySpeed, it will be altered accordingly.
	 */
	
	public void Automatic() {
		Keys keys = game.getKeys();
		while(steps++ <= moves.size()) {
			
			Integer key = moves.get(steps).getValue();
			keys.keyPressed(key);
			try {
				Thread.sleep((long) (((moves.get(steps).getKey() - moves.get(steps-1).getKey())/2) /replaySpeed));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            keys.keyReleased(key);
            try {
				Thread.sleep((long) (((moves.get(steps).getKey() - moves.get(steps-1).getKey())/2) /replaySpeed));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
