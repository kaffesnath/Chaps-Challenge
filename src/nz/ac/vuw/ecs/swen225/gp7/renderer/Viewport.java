package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import nz.ac.vuw.ecs.swen225.gp7.domain.*;


public class Viewport extends JPanel{
	private static final long serialVersionUID = 1L;
	
	public void drawBoard(Board b) {
		Cell[][] cells = b.getCells();
		//Draws background of game, first layer is either wall or free tile
		Stream<Cell> str = Arrays.stream(cells).flatMap(x->Arrays.stream(x));
		str.forEach(c->drawBackground(c));
	}
	public void drawBackground(Cell c) {
		//if the tile is a wall, draw a wall, else draw a free tile.
		Boolean b = c.getType().equals("Wall") ? true : false;
		draw(b ? new Images(c.getType()).img : new Images("Free").img);
	}
	
	public void draw(BufferedImage img) {
		
	}
}
