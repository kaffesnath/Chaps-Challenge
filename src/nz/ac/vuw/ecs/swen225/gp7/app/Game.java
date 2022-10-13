package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.BorderLayout;

import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.TimerTask;

import javax.swing.*;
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
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import nz.ac.vuw.ecs.swen225.gp7.domain.*;
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileManager;
//import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotLoadedException;
import nz.ac.vuw.ecs.swen225.gp7.renderer.*;
import nz.ac.vuw.ecs.swen225.gp7.recorder.*;
import nz.ac.vuw.ecs.swen225.gp7.recorder.Record;

/**
 * Game class is the main hub/center connector of all other components
 * 	handles things such as menu and its functionality, starting games
 *  load/save of levels and replays
 */
public class Game extends JFrame{
	private static final long serialVersionUID = 1L;
	
	//runnable to close levels
	Runnable endLevel = ()->{};
	
	//level pathway constants
	private final String LEVEL1 = "level_1.xml";
	private final String LEVEL2 = "level_2.xml";
	
	//boolean on if the game is paused or not
	private boolean paused = false;
	
	private boolean replay = false;
	
	
	//clock for the game
	java.util.Timer clock = new java.util.Timer();
	int time = 60;
	

	private Level currentLevel;
	public Level getLevel() {
		return currentLevel;
	}
	
	//objects to handle keys presses during menu
	private Keys keys = new Keys();
	public Keys getKeys() {
		return keys;
	}
	
	//controller for the menu
	MenuController controls = new MenuController(this);
	
	
	//A recorder obj for sending recordings to
	Record rec = new Record();
	
	/**
	 * Constructor for game object 
	 * 
	 */
	public Game(){
		this.addKeyListener(controls);
	    this.setFocusable(true);
		assert SwingUtilities.isEventDispatchThread();
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setVisible(true);
	    menu();
	    addWindowListener(new WindowAdapter(){
	      public void windowClosed(WindowEvent e){
	    	  System.out.println("closed");
	    	  }
	    });
	}
	
	
	/**
 	 * The main menu upon launch
	 * handles the main menu screen + buttons
	 * 
	 */
	public void menu() {
		this.setVisible(true);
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
	    
	    var recordbutton = new JButton("Save replay");
		menu.add(recordbutton);
		recordbutton.addActionListener(e->saveReplay(rec));
	    
	    //trying to center the buttons into the middle
	    JComponent box = Box.createHorizontalBox();
	    box.add(Box.createHorizontalGlue());
	    box.add(menu);
	    box.add(Box.createHorizontalGlue());
	    //title at the top plus menu in center
	    add(BorderLayout.CENTER,box);
	    add(BorderLayout.NORTH,welcome);
	    
	    //remove jpanels upon finishing with the menu
	    
	    endLevel=()->{
	     remove(welcome);
	     remove(menu);
	    };
	    endLevel.run(); 
	    //start always starts level 1, later might be from last load?
	    start.addActionListener(e->loadGame(LEVEL1)); //setLevel(1) string "1" and for load "filename"
	    //quit always exits the program
	    quit.addActionListener(e -> closeGame());
	     
	    load.addActionListener(e -> {
	    	setLevel(selectFile());
	    });
	     
	    watch.addActionListener(e->loadReplay());
	    setPreferredSize(new Dimension(500,500));
	    pack();
	}
	
	/**
	 * Quick method to close the game
	 */
	public void closeGame() {
		System.exit(0);
	}
	
	/**
	 * Calls Persistency to save current state of game
	 * passes level object to Persisitency
	 */
	public void saveGame() {
		//TODO: tell domain to give game to persistency and to make new file
		System.out.println("save game here");
		saveReplay(rec);
		
		closeGame();
	}
	
	
	public void saveReplay(Record rec) {
		// call method to save replay
		JFileChooser fileChooser = new JFileChooser();
		File pwd = new File("user.dir");
		fileChooser.setCurrentDirectory(pwd);
		int response = fileChooser.showSaveDialog(null);
		if(response == JFileChooser.APPROVE_OPTION) {
			File fileR = fileChooser.getSelectedFile();
			System.out.println(fileR);
			String str = fileR.getPath();
			try {
				rec.recordToXml(str);
			} catch (ParserConfigurationException | TransformerException e) {
				System.out.println("saving recorder fail");
			}
		}
	}
	
	/**
	 * handle special control + key inputs 
	 * @param The key associated with control
	 */
	public void handleControlKey(int key) {
		switch(key) {
		case KeyEvent.VK_X: closeGame();
			break;
		case KeyEvent.VK_S: saveGame();
			break;
		case KeyEvent.VK_R: setLevel(selectFile());
			break;
		case KeyEvent.VK_1: loadGame(LEVEL1);
			break;
		case KeyEvent.VK_2: loadGame(LEVEL2);
			break;
		}
		
	}
	
	/** 
	 * Method to call recorder to load a saved replay
	 * finds file and sends path to recorder
	 * 
	 */
	public void loadReplay() {
		//select level true as player is a replay
		replay = true;
		//String path = selectFile();
		Replay rep = new Replay();
		String check = selectFile();
		System.out.println(check);
		rep.replay(check, this);
			//rec.resume(pathway);
			//rec.loadReplay(pathway, this);
		//dummyStart();
	}
	
	public String selectFile() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setAcceptAllFileFilterUsed(false);
	    FileNameExtensionFilter filter = new FileNameExtensionFilter("only xml files", "xml");
	    fileChooser.addChoosableFileFilter(filter);
	    String startPath = System.getProperty("user.dir");
	    startPath = startPath + "//src//levels";
	    File pwd = new File(startPath);
		fileChooser.setCurrentDirectory(pwd);
		
		if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			File chosen = fileChooser.getSelectedFile();
			String pathway = chosen.getName();
			String fullpath = chosen.getAbsolutePath();
			System.out.println(pathway);
			System.out.println(fullpath);
			return fullpath;
			//loadGame(pathway);
			//rec.resume(pathway);
			//rec.loadReplay(pathway, this);
		}
		else {
			return "file not selected";
					
		}
	}

	/**
	 * helper method to find filename to send to setLevel
	 * on a preset level
	 */
	public void loadGame(String level) {
		//file explorer
	    //pass path to setLevel
        String startPath = System.getProperty("user.dir");
        String pathway = startPath + "\\src\\levels\\" + level;
        System.out.println("load level: " + level +" here");
        rec.setLevel(level);
        setLevel(pathway); 
	} 
	
	
	/**
	 * control the changing of levels to the level given
	 * @param String levelPath; the level to setup for given as pathway
	 */
	public void setLevel(String levelPath) {
		System.out.println("setLevel called");
		//dummyStart();
		/* persistency domain maybe render ?
		 * persistency.getLevel(levelPath) which passes the info of the game to domain/me?
		 * should have Cell[][],list<entities>, next level if any i.e if level 1 then level 2
		 * would be next. level 2 no next level so home screen. make level in persistency
		 * return here or return all those separately?
		 * 
		 * TODO:
		 * call load file persistency
		 * persisitency creates a level object using info taken from save
		 * persisitency passes level to App
		 * App then can start playing that level using
		 * recorder .start(levelPath)
		 * playLevel(Level level)
		 *
		*/
		try {
			currentLevel = FileManager.loadLevel(levelPath, this);
			System.out.println("tried");
			playLevel(currentLevel);
		} catch (Throwable e) {
			System.out.println("exception:" + e.toString());
			// TODO Auto-generated catch block
			
		}
		
	}
	/**
	 * Pause method to pause the game stopping pings
	 */
	public void pause() {
		//TODO: after ping is figured out to temporary stop it
		System.out.println("called pause");
		paused = true;
		clock.cancel();
	}
	
	/**
	 * unpause method to unpause the game restarting pings 
	 */
	public void unpause() {
		//TODO: unpause
		System.out.println("called unpause");
		paused = false;
		startTime();
	}
	
	public void startTime() {
		clock = new java.util.Timer();
		clock.scheduleAtFixedRate(new TimerTask() {
			public void run() {
				time--;
				System.out.println("Time: "+ time);
				if(time < 0) {
					System.out.println("Game over");
					pause();
				}
			}
		}, 0, 1000);
	}
	
	public void playLevel(Level level) {
		System.out.println("playLevel start");
		
		//new window for the game to run on
		JFrame gameScreen = new JFrame();
		
		//add the viewport
		
		
		JToolBar tool = new JToolBar();
		JButton menu = new JButton("Menu");
		JButton level1 = new JButton("Level 1");
		JButton level2 = new JButton("Level 2");
		JButton save = new JButton("Save");
		JButton load = new JButton("Load");
		JButton quit = new JButton("Quit");
		
		tool.add(menu);
		tool.add(level1);
		tool.add(level2);
		tool.add(save);
		tool.add(load);
		tool.add(quit);
		
		menu.addActionListener(e -> {
			endLevel.run();
			menu();
			});
		level1.addActionListener(e -> {
			//endLevel.run(); 
			loadGame(LEVEL1);
		});
		level2.addActionListener(e -> {
			//endLevel.run(); 
			//gameScreen.dispose();
			loadGame(LEVEL2);
		});
		save.addActionListener(e -> saveGame());
		load.addActionListener(e -> {
			//endLevel.run();
			setLevel(selectFile());
			});
		quit.addActionListener(e -> closeGame());
		
		tool.setFloatable(false);
		
		menu.setFocusable(false);
		level1.setFocusable(false);
		level2.setFocusable(false);
		save.setFocusable(false);
		load.setFocusable(false);
		quit.setFocusable(false);

		gameScreen.add(tool, BorderLayout.NORTH);
		Viewport v = new Viewport(level.board());
		gameScreen.add(v, BorderLayout.CENTER);
		
		//add the key listener for controls
		if(!replay) {
			gameScreen.addKeyListener(level.controller);
			v.addKeyListener(level.controller());
			tool.addKeyListener(level.controller());
		}
		
		//Viewport v = new Viewport(level.board());
		
		//set size and make it visible
		gameScreen.setSize(new Dimension(500, 500));
		gameScreen.setVisible(true);
		
		//what to do when screen closes
		gameScreen.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		//hide menu
		this.setVisible(false);
		
		
		//restart recorder
		rec.reset();
		
		this.time = level.time();
		
		startTime();
		//keys.keyPressed(KeyEvent.VK_W);
		Timer timer = new Timer(50,unused->{
		      assert SwingUtilities.isEventDispatchThread();
		      if(!paused) {
		    	  System.out.println("not paused");
		    	  level.board().ping();
		    	  rec.ping(level.board().getPlayer().getDirection().toString());
		    	  //level.controller().keyPressed(87);
		      }
		      else {
		    	  System.out.println("paused");
		      }
		    	  //level.board().ping();
		    	  //rec.ping(level.board().getPlayer().getDirection().toString());
		      //}
		      //System.out.println("X: "+ newL.board().getPlayer().getX() + " Y:" + newL.board().getPlayer().getY());
		      //System.out.println(newL.board().toString());
		      v.repaint();
		});
		
		endLevel.run();
		//stop timer 
		endLevel=()->{ 
			timer.stop(); 
			System.out.println("end run");
			gameScreen.dispose();
			clock.cancel();
			};
		
			
		gameScreen.addWindowListener(new WindowAdapter(){
			    public void windowClosed(WindowEvent e){
					  timer.stop();  
					  System.out.println("end run");
					  clock.cancel();
			    	  System.out.println("gamescreen close");
			    	  }
			    });
		
		//endLevel.run();
		pack();
		timer.start();
		//TODO: figure out a ping system
		//new viewport().addKeyListener(GameController) from render
		//timer.start{
		//if(paused = false)
		//level.board.ping()
		//render.draw(level.board)
		//recorder.ping(Direction)
		//}
	}
	
	
	
	
	public void dummyStart() {
		System.out.println("dummy called");
		int size = 15;
		Cell[][] c = new Cell[size][size]; 
		for(int i=0; i<size; i++) {
			for(int j=0; j<size; j++) {
				c[j][i] = new Free(j,i);
			}
		}
		
		for(int i=0; i<size; i++) {
			c[i][0] = new Wall(i,0);
			c[0][i] = new Wall(0,i);
			c[i][size-1] = new Wall(i,size-1);
			c[size-1][i] = new Wall(size-1,i);
		}
		
		c[3][3] = new Door(3,3, Colour.Green);
		c[7][7] = new Door(7,7, Colour.Blue);
		
		c[5][5] = new Key(5,5, Colour.Blue);
		
		List<Entity> entities = List.of(new Player(1, 1, c[1][1]));
		Board temp = new Board(1, c, entities, List.of(), 0);
		Level newL = Level.createLevel(temp, this, endLevel, endLevel, 1);
		JFrame gamescreen = new JFrame();
		Viewport v = new Viewport(newL.board());
		gamescreen.add(v);
		gamescreen.addKeyListener(newL.controller());
		
		gamescreen.setSize(new Dimension(500, 500));
		gamescreen.setVisible(true);
		this.setVisible(false);
		gamescreen.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		gamescreen.addWindowListener(new WindowAdapter(){
		      public void windowClosed(WindowEvent e){
		    	  System.out.println("yo why not call");
		    	  endLevel.run();
		    	  }
		    });
		
		//Recorder stuff
		//Record rec = new Record();
		//var recordbutton = new JButton("Start");
		//gamescreen.add(recordbutton);
		//recordbutton.addActionListener(e->saveReplay(rec));
		
		Timer timer = new Timer(50,unused->{
		      assert SwingUtilities.isEventDispatchThread();
		      
		      newL.board().ping();
		      rec.ping(newL.board().getPlayer().getDirection().toString());
		      //System.out.println("X: "+ newL.board().getPlayer().getX() + " Y:" + newL.board().getPlayer().getY());
		      //System.out.println(newL.board().toString());
		      v.repaint();
		});
		endLevel.run();
		endLevel=()->{ 
			timer.stop(); 
			remove(v); 
			System.out.println("end run");
			menu();
			};
		//endLevel.run();
		pack();
		timer.start();
		
	}
}
