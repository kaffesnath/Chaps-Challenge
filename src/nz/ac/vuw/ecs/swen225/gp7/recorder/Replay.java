package nz.ac.vuw.ecs.swen225.gp7.recorder;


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



public class Replay extends JFrame{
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
	    var quit = new JButton("Quit replay");
	    
	    //buttons part of their own layout manager
	    replay.add(load);
	    replay.add(stepByStep);
	    replay.add(automatic);
	    replay.add(quit);
	    replay.add(replaySpeedQuater);
	    replay.add(replaySpeedHalf);
	    replay.add(replaySpeedX1);
	    replay.add(replaySpeedOnePointFive);
	    replay.add(replaySpeedTwoPointFive);
	    
	    
	    
	    //trying to center the buttons into the middle
	    JComponent box = Box.createHorizontalBox();
	    box.add(Box.createHorizontalGlue());
	    box.add(replay);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    box.add(BorderLayout.CENTER,box);
	    box.add(BorderLayout.NORTH,welcome);
	    
	    
	     
	     //start always starts level 1, later might be from last load?
	     //quit always exits the program
	     
		 Record rec = new Record();
	     
	     
	     
	     quit.addActionListener(e -> closePhase());
	     
	     load.addActionListener(e -> rec.LoadFromXML(filepath));
	     load.addActionListener(e -> rec.startGame(game));
	     //Need to create an initatial gamestate an run methods
	     box.setPreferredSize(new Dimension(500,500));
	     pack();
	     
	     
	     
	     replaySpeedQuater.addActionListener(e -> rec.setReplaySpeed(0.25));
	     replaySpeedHalf.addActionListener(e -> rec.setReplaySpeed(0.5));
		 replaySpeedX1.addActionListener(e -> rec.setReplaySpeed(1));
		 replaySpeedOnePointFive.addActionListener(e -> rec.setReplaySpeed(1.5));
		 replaySpeedTwoPointFive.addActionListener(e -> rec.setReplaySpeed(2.5));
	     
	     
	     stepByStep.addActionListener(e -> rec.StepByStep());
	     
	     automatic.addActionListener(e -> rec.Automatic());
	     
	     
	   //remove jpanels upon finishing with the menu
		  closePhase.run();
		    closePhase=()->{
		    	remove(load);
		    	remove(stepByStep);
		    	remove(automatic);
		    	remove(quit);
		    	remove(replaySpeedQuater);
		    	remove(replaySpeedHalf);
			    remove(replaySpeedX1);
			    remove(replaySpeedOnePointFive);
			    remove(replaySpeedTwoPointFive);
		     
		     };
	     
	     
	}

	public void closePhase() {
		System.exit(0);
	}
}
