package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * @author collinnath1
 * 
 * The info tile gives hints to the player
 *
 */
public class InfoField implements Cell{
	private int x;
	private int y;
	private String infoText;
	
	/**
	 * @param y the position of the cell in the y co-ordinate
	 * @param x the position of the cell in the x co-ordinate
	 * @param text the text that is given to the user once
	 */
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
	
	/**
	 * @return the info text on the cell
	 */
	public String getInfoText() {
		return this.infoText;
	}
	
}
