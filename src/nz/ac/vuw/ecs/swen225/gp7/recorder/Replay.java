import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import nz.ac.vuw.ecs.swen225.gp7.app.*;
import nz.ac.vuw.ecs.swen225.gp7.persistency.*;

String filepath = "";
Game game = new Game();

class Replay {

	public void replay(String file, Game g) {
		filpath = file;
		game = g;
	
	}

	private void replayer() {
		//buttons and menu for start screen
		JPanel replay = new JPanel();
		var welcome =new JLabel("Replay!");
		menu.setLayout(new BoxLayout(replay, BoxLayout.Y_AXIS));
		var load = new JButton("Load Level");
		var stepByStep = new JButton("Step By Step");
	    var automatic = new JButton("Automatic");
	    var replaySpeedX0.25 = new JButton("0.25X");
	    var replaySpeedX0.5 = new JButton("0.5X");
	    var replaySpeedX1 = new JButton("1X");
	    var replaySpeedX1.5 = new JButton("1.5X");
	    var replaySpeedX2.5 = new JButton("2X");
	    var quit = new JButton("Quit replay");
	    
	    //buttons part of their own layout manager
	    replay.add(load);
	    replay.add(stepByStep);
	    replay.add(automatic);
	    replay.add(quit);
	    replay.add(replaySpeedX0.25);
	    replay.add(replaySpeedX0.5);
	    replay.add(replaySpeedX1);
	    replay.add(replaySpeedX1.5);
	    replay.add(replaySpeedX2.5);
	    
	    
	    
	    //trying to center the buttons into the middle
	    JComponent box = Box.createHorizontalBox();
	    box.add(Box.createHorizontalGlue());
	    box.add(menu);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    add(BorderLayout.CENTER,box);
	    add(BorderLayout.NORTH,welcome);
	    
	    
	     
	     //start always starts level 1, later might be from last load?
	     //quit always exits the program
	     
		 Record rec = new Record();
	     
	     
	     
	     quit.addActionListener(e -> closePhase());
	     
	     load.addActionListener(e -> rec.loadFromXML(filepath));
	     load.addActionListener(e -> rec.setGame(g));
	     //Need to create an initatial gamestate an run methods
	     setPreferredSize(new Dimension(500,500));
	     pack();
	     
	     
	     
	     replaySpeedX0.25.addActionListner(e -> rec.setReplaySpeed(0.25));
		 replaySpeedX0.5.addActionListner(e -> rec.setReplaySpeed(0.5));
		 replaySpeedX1.addActionListner(e -> rec.setReplaySpeed(1));
		 replaySpeedX1.5.addActionListner(e -> rec.setReplaySpeed(1.5));
		 replaySpeedX2.5.addActionListner(e -> rec.setReplaySpeed(2.5));
	     
	     
	     stepByStep.addActionListner(e -> rec.StepByStep());
	     
	     automatic.addActionListner(e -> rec.Automatic());
	     
	     
	   //remove jpanels upon finishing with the menu
		  closePhase.run();
		    closePhase=()->{
		    	remove.add(load);
		    	remove.add(stepByStep);
		    	remove.add(automatic);
		    	remove.add(quit);
		    	remove.add(replaySpeedX0.25);
		    	remove.add(replaySpeedX0.5);
			    remove.add(replaySpeedX1);
			    remove.add(replaySpeedX1.5);
			    remove.add(replaySpeedX2.5);
		     
		     };
	     
	     
	}
}