import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;

<<<<<<< HEAD

import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import nz.ac.vuw.ecs.swen225.gp7.app.*;
import java.awt.BorderLayout;



class Replay extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String filepath = "";
	Game game = new Game();
	public void replay(String file, Game g) {
		filepath = file;
		game = g;
		
		assert SwingUtilities.isEventDispatchThread();
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    
	    Runnable closePhase = ()->{};
		//buttons and menu for start screen
		JPanel replay = new JPanel();
		var welcome =new JLabel("Replay!");
		replay.setLayout(new BoxLayout(replay, BoxLayout.Y_AXIS));
		var load = new JButton("Load Level");
		var stepByStep = new JButton("Step By Step");
	    var automatic = new JButton("Automatic");
	    var replaySpeedQuater = new JButton("0.25X");
	    var replaySpeedHalf = new JButton("0.5X");
	    var replaySpeedX1 = new JButton("1X");
	    var replaySpeedOnePointFive = new JButton("1.5X");
	    var replaySpeedTwoPointFive = new JButton("2X");
=======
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
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
	    var quit = new JButton("Quit replay");
	    
	    //buttons part of their own layout manager
	    replay.add(load);
	    replay.add(stepByStep);
	    replay.add(automatic);
	    replay.add(quit);
<<<<<<< HEAD
	    replay.add(replaySpeedQuater);
	    replay.add(replaySpeedHalf);
	    replay.add(replaySpeedX1);
	    replay.add(replaySpeedOnePointFive);
	    replay.add(replaySpeedTwoPointFive);
=======
	    replay.add(replaySpeedX0.25);
	    replay.add(replaySpeedX0.5);
	    replay.add(replaySpeedX1);
	    replay.add(replaySpeedX1.5);
	    replay.add(replaySpeedX2.5);
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
	    
	    
	    
	    //trying to center the buttons into the middle
	    JComponent box = Box.createHorizontalBox();
	    box.add(Box.createHorizontalGlue());
<<<<<<< HEAD
	    box.add(replay);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    box.add(BorderLayout.CENTER,box);
	    box.add(BorderLayout.NORTH,welcome);
=======
	    box.add(menu);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    add(BorderLayout.CENTER,box);
	    add(BorderLayout.NORTH,welcome);
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
	    
	    
	     
	     //start always starts level 1, later might be from last load?
	     //quit always exits the program
	     
		 Record rec = new Record();
	     
	     
	     
	     quit.addActionListener(e -> closePhase());
	     
<<<<<<< HEAD
	     load.addActionListener(e -> rec.LoadFromXML(filepath));
	     load.addActionListener(e -> rec.startGame(game));
	     //Need to create an initatial gamestate an run methods
	     box.setPreferredSize(new Dimension(500,500));
=======
	     load.addActionListener(e -> rec.loadFromXML(filepath));
	     load.addActionListener(e -> rec.setGame(g));
	     //Need to create an initatial gamestate an run methods
	     setPreferredSize(new Dimension(500,500));
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
	     pack();
	     
	     
	     
<<<<<<< HEAD
	     replaySpeedQuater.addActionListener(e -> rec.setReplaySpeed(0.25));
	     replaySpeedHalf.addActionListener(e -> rec.setReplaySpeed(0.5));
		 replaySpeedX1.addActionListener(e -> rec.setReplaySpeed(1));
		 replaySpeedOnePointFive.addActionListener(e -> rec.setReplaySpeed(1.5));
		 replaySpeedTwoPointFive.addActionListener(e -> rec.setReplaySpeed(2.5));
	     
	     
	     stepByStep.addActionListener(e -> rec.StepByStep());
	     
	     automatic.addActionListener(e -> rec.Automatic());
=======
	     replaySpeedX0.25.addActionListner(e -> rec.setReplaySpeed(0.25));
		 replaySpeedX0.5.addActionListner(e -> rec.setReplaySpeed(0.5));
		 replaySpeedX1.addActionListner(e -> rec.setReplaySpeed(1));
		 replaySpeedX1.5.addActionListner(e -> rec.setReplaySpeed(1.5));
		 replaySpeedX2.5.addActionListner(e -> rec.setReplaySpeed(2.5));
	     
	     
	     stepByStep.addActionListner(e -> rec.StepByStep());
	     
	     automatic.addActionListner(e -> rec.Automatic());
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
	     
	     
	   //remove jpanels upon finishing with the menu
		  closePhase.run();
		    closePhase=()->{
<<<<<<< HEAD
		    	remove(load);
		    	remove(stepByStep);
		    	remove(automatic);
		    	remove(quit);
		    	remove(replaySpeedQuater);
		    	remove(replaySpeedHalf);
			    remove(replaySpeedX1);
			    remove(replaySpeedOnePointFive);
			    remove(replaySpeedTwoPointFive);
=======
		    	remove.add(load);
		    	remove.add(stepByStep);
		    	remove.add(automatic);
		    	remove.add(quit);
		    	remove.add(replaySpeedX0.25);
		    	remove.add(replaySpeedX0.5);
			    remove.add(replaySpeedX1);
			    remove.add(replaySpeedX1.5);
			    remove.add(replaySpeedX2.5);
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
		     
		     };
	     
	     
	}
<<<<<<< HEAD

	public void closePhase() {
		System.exit(0);
	}
=======
>>>>>>> fbd8f0b69d604ab5fc0a2212f3627acdd65d8cae
}