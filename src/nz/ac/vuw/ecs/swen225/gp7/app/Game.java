package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Game extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	//runnable to close levels
	Runnable endLevel = ()->{};
	
	Game(){
		assert SwingUtilities.isEventDispatchThread();
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setVisible(true);
	    menu();
	    addWindowListener(new WindowAdapter(){
	      public void windowClosed(WindowEvent e){endLevel.run();}
	    });
	}
	
	
	/**
	 * The main menu upon launch
	 * handles the main menu screen + buttons
	 * 
	 */
	private void menu() {
		//buttons and menu for start screen
		JPanel menu = new JPanel();
		var welcome =new JLabel("Chaps challenge!");
		menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
		var start = new JButton("Start");
	    var load = new JButton("Load Level");
	    var watch = new JButton("Watch replay");
	    var quit = new JButton("Quit game");
	    
	    //buttons part of their own layout manager
	    menu.add(start);
	    menu.add(load);
	    menu.add(watch);
	    menu.add(quit);
	    
	    //trying to center the buttons into the middle
	    JComponent box = Box.createHorizontalBox();
	    box.add(Box.createHorizontalGlue());
	    box.add(menu);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    add(BorderLayout.CENTER,box);
	    add(BorderLayout.NORTH,welcome);
	    
	    //remove jpanels upon finishing with the menu
	    endLevel.run();
	    endLevel=()->{
	     remove(welcome);
	     remove(start);
	     };
	     
	     //start always starts level 1, later might be from last load?
	     start.addActionListener(e->setLevel("level1")); //setLevel(1) string "1" and for load "filename"
	     //quit always exits the program
	     quit.addActionListener(e -> closeGame());
	     
	     load.addActionListener(e -> loadGame());
	     setPreferredSize(new Dimension(500,500));
	     pack();
	}
	
	/**
	 * Quick method to close the game
	 */
	void closeGame() {
		System.exit(0);
	}
	
	void saveGame() {
		//TODO: tell domain to give game to persistency and to make new file
		closeGame();
	}
	
	/**
	 * handle special control + key inputs 
	 * @param The key associated with control
	 */
	void handleControlKey(KeyEvent key) {
		//check if control is down
		if(key.isControlDown()) {
			switch(key.getKeyCode()) {
			case KeyEvent.VK_X: closeGame();
				break;
			case KeyEvent.VK_S: saveGame();
				break;
			case KeyEvent.VK_R: loadGame();
				break;
			case KeyEvent.VK_1: setLevel("1");
				break;
			case KeyEvent.VK_2: setLevel("2");
				break;
			}
		}
	}
	
	/**
	 * helper method to find filename to send to setLevel
	 */
	void loadGame() {
		//file explorer
	    //pass path to setLevel
		JFileChooser fileChooser = new JFileChooser();
		File pwd = new File(System.getProperty("user.dir"));
		fileChooser.setCurrentDirectory(pwd);
		//TODO: will have to add a filter for xml files
		
		if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			File chosen = fileChooser.getSelectedFile();
			String pathway = chosen.getPath();
			setLevel(pathway);
		}
	}
	
	/**
	 * control the changing of levels to the level given
	 * @param String levelPath; the level to setup for given as pathway
	 */
	void setLevel(String levelPath) {
		/* persistency domain maybe render ?
		 * persistency.getLevel(levelPath) which passes the info of the game to domain/me?
		 * should have Cell[][],list<entities>, next level if any i.e if level 1 then level 2
		 * would be next. level 2 no next level so home screen. make level in persistency
		 * return here or return all those separately?
		 *
		*/
		
	}
	
	void pause() {
		//TODO: after ping is figured out to temporary stop it
	}
	
	void unpause() {
		//TODO: unpause
	}
	
	void playLevel() {
		//TODO: figure out a ping system
	}
}
