package nz.ac.vuw.ecs.swen225.gp7.recorder;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import nz.ac.vuw.ecs.swen225.gp7.app.*;


/**
 * Creates Replay class which extends JFrame for menu.
 */
public class Replay extends JFrame {
  
  /**
   * Creates local variables.
   */
  private static final long serialVersionUID = 1L;
  String filepath = "";
  Game game;
  int steps = 1;
  boolean isAutomatic = false;
  boolean loaded = false;
  Runnable closePhase = () -> {
  };
  /**
   * Creates void replay to be called by app when running a replay.
   */
  
  public void replay(String file, Game g) {
    System.out.println("replay screen");
    game = g;
    filepath = file;

    assert SwingUtilities.isEventDispatchThread();
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    
    game.setVisible(false);
    
    // buttons and menu for start screen
    JFrame screen = new JFrame();
    screen.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    JPanel replay = new JPanel();
    
    //Creates all of the buttons.
    var welcome = new JLabel("Replay!");
    replay.setLayout(new BoxLayout(replay, BoxLayout.Y_AXIS));
    List<JButton> buttonList = List.of(new JButton("Start replay"), new JButton("Step By Step"),
        new JButton("Automatic"), new JButton("0.25X"), new JButton("0.5X"), new JButton("1X"), 
        new JButton("1.5X"), new JButton("2X"), new JButton("Quit replay"));
    buttonList.forEach(e -> replay.add(e));
    
    
    //Centers all the buttons
    // trying to center the buttons into the middle
    JComponent box = Box.createHorizontalBox();
    box.add(Box.createHorizontalGlue());
    box.add(replay);
    box.add(Box.createHorizontalGlue());
    // title at the top plus menu in center
    add(BorderLayout.CENTER, box);
    add(BorderLayout.NORTH, welcome);

    
    Record rec = new Record();

    ArrayList<AbstractMap.SimpleEntry<Integer, String>> moves = rec.loadFromXml(filepath);

    Replayer rep = new Replayer(moves, g);
    box.setPreferredSize(new Dimension(500, 500));

    //Adds action listner to all buttons
    
    buttonList.get(0).addActionListener(e -> game.loadGame(rec.getLevel()));
    buttonList.get(0).addActionListener(e -> game.pause());
    buttonList.get(1).addActionListener(e -> rep.stepByStep(steps++, false));
    buttonList.get(2).addActionListener(e -> g.automaticReplay(rep));
    buttonList.get(3).addActionListener(e -> rep.setReplaySpeed(0.25));
    buttonList.get(4).addActionListener(e -> rep.setReplaySpeed(0.5));
    buttonList.get(5).addActionListener(e -> rep.setReplaySpeed(1));
    buttonList.get(6).addActionListener(e -> rep.setReplaySpeed(1.5));
    buttonList.get(7).addActionListener(e -> rep.setReplaySpeed(2));
    buttonList.get(8).addActionListener(e -> closePhase.run());
        
    closePhase.run();
    closePhase = () -> {
      buttonList.forEach(e -> remove(e));
      screen.dispose();
      //screen.setVisible(false);
      game.setVisible(true);
      
    };

    screen.add(replay);

    screen.setSize(new Dimension(500, 500));
    screen.setVisible(true);
    pack();
  }


}