package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class InfoField implements Cell{
	private int x;
	private int y;
	private String infoText;
	
	public InfoField(int y, int x, String text) {
		this.x = x;
		this.y = y;
		this.infoText = text;
	}

	@Override
	public Boolean canMoveOn(Board board, Entity target) {
		return target instanceof Player;
	}

	@Override
	public Cell act(Board board) {
		// display help text to the user
		
		//create a new JFrame to display the text
		JFrame infoFrame = new JFrame();
		JPanel textField = new JPanel();
		//JLabel text = new JLabel("Hint...");
		JLabel text = new JLabel(this.infoText);
		textField.add(text);
		infoFrame.add(textField);
		
		infoFrame.setSize(new Dimension(300, 300));
		infoFrame.setVisible(true);
		board.setInfo(this.infoText);
		return this;
	}

	@Override
	public int getX() {
		return x;
	}

	@Override
	public int getY() {
		return y;
	}

	public String toString() {
		return "I";
	}

	@Override
	public String getType() {
		return "InfoField";
	}
	
	public String getInfoText() {
		return this.infoText;
	}
	
}
