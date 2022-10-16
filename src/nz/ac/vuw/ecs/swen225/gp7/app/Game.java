package nz.ac.vuw.ecs.swen225.gp7.app;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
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
import nz.ac.vuw.ecs.swen225.gp7.persistency.FileWritingException;
import nz.ac.vuw.ecs.swen225.gp7.persistency.GameNotSavedException;
import nz.ac.vuw.ecs.swen225.gp7.recorder.*;
import nz.ac.vuw.ecs.swen225.gp7.recorder.Record;
import nz.ac.vuw.ecs.swen225.gp7.renderer.*;


/**
 * Game class is the main hub/center connector of all other components handles
 * things such as menu and its functionality. starting games load/save of levels
 * and replays
 *
 * @author leonard
 */
public class Game extends JFrame {
  private static final long serialVersionUID = 1L;

  // runnable to close levels
  Runnable endLevel = () -> {
  };

  // level pathway constants
  private static final String LEVEL1 = "level1.xml";
  private static final String LEVEL2 = "level2.xml";

  private final int refreshRate = 100;

  // boolean on if the game is paused or not
  private boolean paused = false;

  private boolean isGame = true;

  private boolean inGame = false;

  private boolean isAutomatic = false;

  // clock for the game
  private java.util.Timer clock = new java.util.Timer();

  private TimerTask task;

  private int time = 60;

  private int steps = 0;

  private JLabel timeLabel;

  private Level currentLevel;

  public Level getLevel() {
    return currentLevel;
  }
  
  /**
   *  helper method for fuzz to check file getter.
   *
   * @param level the string of the level wanted
   * @return level obj specified by a string
   */
  public Level getLevel(String level) {
    try {
      return FileManager.loadLevel(level, this);      
    } catch (Exception e) {
      System.out.println(e);
      return null;
    }
  }

  // private Viewport currentView;

  /*
   * public Viewport getViewport() { return currentView; }
   */

  // objects to handle keys presses during menu
  private Keys keys = new Keys();

  public Keys getKeys() {
    return keys;
  }

  // controller for the menu
  MenuController controls = new MenuController(this);

  // A recorder obj for sending recordings to
  Record rec = new Record();

  public Replayer rep;

  /**
   * Constructor for game object.
   * 
   */
  public Game() {
    this.addKeyListener(controls);
    this.setFocusable(true);
    // causes problems with static testing from other models
    // assert SwingUtilities.isEventDispatchThread();
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setVisible(true);
    menu();
    addWindowListener(new WindowAdapter() {
      public void windowClosed(WindowEvent e) {
        System.out.println("closed");
        closeGame();
      }
    });
  }

  public Game(boolean isTest) {
    isGame = isTest;
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
  }

  /**
   * The main menu upon launch handles the main menu screen + buttons.
   * 
   */
  public void menu() {
    rec.reset();
    inGame = false;
    isAutomatic = false;
    // this.setVisible(true);
    // buttons and menu for start screen
    JPanel menu = new JPanel();
    menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
    var start = new JButton("Start");
    var load = new JButton("Load Level");
    var watch = new JButton("Watch replay");
    var quit = new JButton("Quit game");

    // buttons part of their own layout manager
    menu.add(start);
    menu.add(load);
    menu.add(watch);
    menu.add(quit);

    // trying to center the buttons into the middle
    JComponent box = Box.createHorizontalBox();
    box.add(Box.createHorizontalGlue());
    box.add(menu);
    box.add(Box.createHorizontalGlue());

    var welcome = new JLabel("Chaps challenge!");

    // remove jpanels upon finishing with the menu
    endLevel.run();
    endLevel = () -> {
      remove(welcome);
      // remove(menu);
      remove(box);
    };
    
    isGame = true;
    // title at the top plus menu in center
    add(BorderLayout.CENTER, box);
    add(BorderLayout.NORTH, welcome);

    // start always starts level 1, later might be from last load?
    start.addActionListener(e -> loadGame(LEVEL1));
    // setLevel(1) string "1" and for load "filename"

    // quit always exits the program
    quit.addActionListener(e -> closeGame());

    // loads a game selected
    load.addActionListener(e -> {
      setLevel(selectFile());
    });

    // loads a replay
    watch.addActionListener(e -> loadReplay());
    setPreferredSize(new Dimension(500, 500));

    repaint();
    pack();
  }

  /**
   * Quick method to close the game.
   */
  public void closeGame() {
    System.exit(0);
  }

  /**
   * Calls Persistency to save current state of game passes level object. Also
   * calls recorder to save a replay
   */
  public void saveAll(Level lev) {
    pause();
    // try saving a recording
    try {
      rec.recordToXml(saveReplay());
    } catch (ParserConfigurationException | TransformerException e) {
      System.out.println("saving recorder fail");
    }

    // try saving a game
    try {
      FileManager.saveGame(saveGame(), lev);
    } catch (GameNotSavedException e) {
      System.out.println("file not found");
    } catch (FileWritingException e) {
      System.out.println("save unsucessful");
    } finally {
      closeGame();
    }
  }

  /**
   * file chooser for choosing file name to save as.
   *
   * @return str the string name of the file
   */
  public String saveGame() {
    // call method to save replay
    JFileChooser fileChooser = new JFileChooser();
    File pwd = new File("user.dir");
    fileChooser.setAcceptAllFileFilterUsed(false);
    FileNameExtensionFilter filter = new FileNameExtensionFilter("save game xml files", "xml");
    fileChooser.addChoosableFileFilter(filter);
    fileChooser.setCurrentDirectory(pwd);
    int response = fileChooser.showSaveDialog(null);
    if (response == JFileChooser.APPROVE_OPTION) {
      File fileR = fileChooser.getSelectedFile();
      String str = fileR.getName();
      return str;
    }
    return null;
  }

  /**
   * method to choose a place to place the replay files.
   *
   * @return str the full path to save the file
   */
  public String saveReplay() {
    // call method to save replay
    JFileChooser fileChooser = new JFileChooser();
    File pwd = new File("user.dir");
    fileChooser.setAcceptAllFileFilterUsed(false);
    FileNameExtensionFilter filter = new FileNameExtensionFilter("recording xml files", "xml");
    fileChooser.addChoosableFileFilter(filter);
    fileChooser.setCurrentDirectory(pwd);
    int response = fileChooser.showSaveDialog(null);
    if (response == JFileChooser.APPROVE_OPTION) {
      File fileR = fileChooser.getSelectedFile();
      String str = fileR.getPath();
      return str;

    }
    return null;
  }

  /**
   * handle special control + key inputs.
   *
   * @param key associated with control
   */
  public void handleControlKey(int key) {
    switch (key) {
      case KeyEvent.VK_X:
        closeGame();
        break;
      case KeyEvent.VK_S:
        saveAll(currentLevel);
        break;
      case KeyEvent.VK_R:
        rec.reset();
        setLevel(selectFile());
        break;
      case KeyEvent.VK_1:
        rec.reset();
        loadGame(LEVEL1);
        break;
      case KeyEvent.VK_2:
        rec.reset();
        loadGame(LEVEL2);
        break;
      default:
        break;
    }

  }

  /**
   * Method to call recorder to load a saved replay finds file and sends path to
   * recorder.
   * 
   */
  public void loadReplay() {
    // select level true as player is a replay
    isGame = false;
    Replay rep = new Replay();
    String check = selectFile();
    if (!check.equals("file not selected")) {
      rep.replay(check, this);
    }
  }

  /**
   * method to select a file and get the file path to that file.
   *
   * @return selectFile the pathway to the selected file
   */
  public String selectFile() {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setAcceptAllFileFilterUsed(false);
    FileNameExtensionFilter filter = new FileNameExtensionFilter("only xml files", "xml");
    fileChooser.addChoosableFileFilter(filter);
    String startPath = System.getProperty("user.dir");
    File pwd = new File(startPath);
    fileChooser.setCurrentDirectory(pwd);

    if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
      File chosen = fileChooser.getSelectedFile();
      String fullpath = chosen.getAbsolutePath();
      return fullpath;
    } else {
      return "file not selected";

    }
  }

  /**
   * helper method to find filename to send to setLevel on a preset level.
   */
  public void loadGame(String level) {
    // file explorer
    // pass path to setLevel
    String startPath = System.getProperty("user.dir");
    // "\\src\\levels\\ for windows, /src/levels/ for linux
    String pathway = startPath + "/src/levels/" + level;
    setLevel(pathway);
  }

  /**
   * control the changing of levels to the level given.
   *
   * @param levelPath the level to setup for given as pathway
   */
  public void setLevel(String levelPath) {
    // try getting the level out of filemanager
    try {
      rec.setLevel(levelPath);
      currentLevel = FileManager.loadLevel(levelPath, this);
      // currentView = new Viewport(currentLevel.board());
      playLevel(currentLevel);
    } catch (Throwable e) {
      System.out.println("exception: " + e.toString());

    }

  }

  /**
   * Pause method to pause the game stopping pings.
   */
  public void pause() {
    paused = true;
    clock.cancel();
  }

  /**
   * unpause method to unpause the game restarting pings.
   */
  public void unpause() {
    paused = false;
    startTime();
  }

  /**
   * method to start the timer/ restart the timer. that every second reduces the
   * time left.
   */
  public void startTime() {
    this.clock = new java.util.Timer("clock1");
    this.task = new TimerTask() {
      public void run() {
        if (!inGame || paused) {
          this.cancel();
        }
        task = this;
        time--;
        timeLabel.setText("Time: " + time);
        if (time <= 0) {
          currentLevel.board().doGameOver();
        }
      }
    };
    this.clock.scheduleAtFixedRate(task, 0, 1000);

  }

  /**
   * Method to play the selected and created level. Handles The UI of the game
   * screen and the updating of the game during play
   *
   * @param level the level object that is created in setlevel
   */
  public void playLevel(Level level) {

    inGame = true;
    // labels panel
    JPanel text = new JPanel();

    // label for displaying time
    timeLabel = new JLabel("Time Left: " + this.time);

    // label for displaying coins collected and keys
    JLabel coinsCollected = new JLabel("Chips Collected: " + level.board().getTreasureChest());

    JLabel keysCollected = new JLabel("Keys Collected: ");

    text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

    text.add(timeLabel);
    text.add(coinsCollected);
    text.add(keysCollected);


    // tool bar with all the buttons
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


    // tool bar functions
    menu.addActionListener(e -> {
      menu();
    });
    level1.addActionListener(e -> {
      loadGame(LEVEL1);
    });
    level2.addActionListener(e -> {
      loadGame(LEVEL2);
    });
    save.addActionListener(e -> saveAll(currentLevel));
    load.addActionListener(e -> {
      setLevel(selectFile());
    });
    quit.addActionListener(e -> closeGame());

    // tool bar focuses set false
    tool.setFloatable(false);

    // buttons focuses set to false
    menu.setFocusable(false);
    level1.setFocusable(false);
    level2.setFocusable(false);
    save.setFocusable(false);
    load.setFocusable(false);
    quit.setFocusable(false);

    // label focuses
    timeLabel.setFocusable(false);

    //new viewport for displaying the game
    Viewport currentView = new Viewport(level.board());

    
    //set time to the level time limit
    this.time = level.time();

    Timer timer = new Timer(refreshRate, unused -> {
      assert SwingUtilities.isEventDispatchThread();
      // if paused don't do anything on board
      if (!paused) {
        //ping the board and the recorder
        level.board().ping();
        rec.ping(level.board().getPlayer().getDirection().toString());
        
        //show number of coins collected vs total
        coinsCollected
            .setText("Coins Collected: " + level.board().getTreasureChest() 
                + "/" + level.board().getTotalTreasure());
        
        //get the player keys and gather them to print to UI
        List<Key> playerKeys = level.board().getKeys();
        String keyString = "";
        for (Key k : playerKeys) {
          keyString += k.getColour() + ",";
        }
        

        keysCollected.setText("Keys Collected: " + keyString);
      }

      if (isAutomatic) {
        rep.stepByStep(steps++, isAutomatic);

      }

      currentView.repaint();
    });

    GameController gameControl = level.controller();
    
    //end of level closes level and cleans the frame
    endLevel.run();
    endLevel = () -> {
      timer.stop();
      if (isGame && task != null) {
        clock.cancel();
        task.cancel();
      }
      this.remove(tool);
      this.remove(text);
      this.remove(currentView);
      this.removeKeyListener(gameControl);
    };

    // start the timers for the game
    timer.start();
    
    //if not a test or replay certain functionality needs to be available
    if (isGame) {
      startTime();
      this.addKeyListener(gameControl);
      this.removeKeyListener(controls);
    }
    
    
    //add the panels and buttons and the visible game
    this.add(currentView, BorderLayout.CENTER);
    this.add(tool, BorderLayout.NORTH);
    this.add(text, BorderLayout.EAST);

    pack();
  }
  
  /**
   * helper method for replay to play replay
   * without pressing buttons.
   *
   * @param rep the replayer that is being played
   */
  public void automaticReplay(Replayer rep) {
    steps = 0;
    this.rep = rep;
    isAutomatic = true;

  }

  /**
   * helper method for replay to control the replay movement.
   *
   * @param move the move they wish to do
   */
  public void replayStep(String move) {
    switch (move) {
      case "Up":
        currentLevel.board().getPlayer().setDirection(Direction.Up);
        break;
      case "Left":
        currentLevel.board().getPlayer().setDirection(Direction.Left);
        break;
      case "Right":
        currentLevel.board().getPlayer().setDirection(Direction.Right);
        break;
      case "Down":
        currentLevel.board().getPlayer().setDirection(Direction.Down);
        break;
      case "None":
        currentLevel.board().getPlayer().setDirection(Direction.None);
        break;
      default:
        break;
    }
  }

}
