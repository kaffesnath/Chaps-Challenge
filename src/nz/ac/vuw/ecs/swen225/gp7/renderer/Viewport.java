package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;
import javax.swing.JPanel;
import nz.ac.vuw.ecs.swen225.gp7.domain.*;


public class Viewport extends JPanel{
	private static final long serialVersionUID = 1L;
	public static final int tileSize = 32;
	private Board board;
	
	public Viewport(Board b) {
		this.board = b;
	}
	
	@Override
	public void paintComponent(Graphics g) {
		//Cell[][] cells = board.getCells();
		Cell[][] cells = {{new Player(0, 0, null), new ExitLock(0, 1), new Exit(0, 2)}, {new Key(1, 0, Colour.Red), new Door(1, 1, Colour.Blue), new Treasure(1, 2)}, {new InfoField(2, 0, "Yeah"), new Wall(2, 1), new Free(2, 2)}};
		//Draws background of game, first layer is either wall or free tile
		Stream<Cell> str = Arrays.stream(cells).flatMap(x->Arrays.stream(x));
		str.forEach(c->drawBackground(c, g));
		//Draws item in games, entities and items
		Stream<Cell> items = Arrays.stream(cells).flatMap(x->Arrays.stream(x));
		items.forEach(c->drawItems(c, g));
	}
	public void drawBackground(Cell c, Graphics g) {
		//if the tile is a wall, draw a wall, else draw a free tile.
		Boolean b = c.getType().equals("Wall") ? true : false;
		draw(c, b ? new Images(c.getType()).img : new Images("Free").img, g);
	}
	public void drawItems(Cell c, Graphics g) {
		draw(c, new Images(c.getType()).img, g);
	}
	
	public void draw(Cell c, BufferedImage img, Graphics g) {
		int x = c.getX() * tileSize;
		int y = c.getY() * tileSize;
		g.drawImage(img, x, y, null);
	}
	
	public static void main(String[] args) {
		JFrame j = new JFrame();
		Viewport p = new Viewport(null);
		j.getContentPane().add(p);
		j.setSize(new Dimension(500, 500));
		j.setVisible(true);
	}
}
