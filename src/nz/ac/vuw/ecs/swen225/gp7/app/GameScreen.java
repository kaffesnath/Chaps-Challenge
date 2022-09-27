package nz.ac.vuw.ecs.swen225.gp7.app;

import javax.swing.JPanel;


public class GameScreen extends JPanel{
	private static final long serialVersionUID = 1L;
	  
	  public GameScreen(Model model){ this.model=model; }
	  
	  Model model;
	  Keys keys = new Keys();
}
