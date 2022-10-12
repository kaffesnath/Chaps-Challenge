package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.Stream;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import nz.ac.vuw.ecs.swen225.gp7.domain.*;


public class Viewport extends JPanel{
	private static final long serialVersionUID = 1L;
	public static final int tileSize = 32;
	public static final int viewSize = 9;
	
	int animationTimer = 0;
	
	int x = 0;
	int y = 0;
	private Board board;
	
	public Viewport(Board b) {
		this.board = b;
		makeSounds();
	}
		
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Cell[][] cells = drawView(board.getCells());
		x = 0;
		y = 0;
		//Draws item in games, entities and items
		Arrays.stream(cells).flatMap(x->Arrays.stream(x)).forEach(c->drawItems(c, g));
	}
	public void drawItems(Cell c, Graphics g) {
		Boolean entity = c instanceof Entity;
		Boolean drawInfo = false;
		if(entity) {
			Entity en = (Entity) c;
			if(en.getPreviousCell().getType().equals("InfoField") && en.getType().equals("Player")) {
				drawInfo = true;
				draw(c, new Images("Free").img, g, y, x);
			}
			draw(c, new Images(((Entity) c).getPreviousCell().getType()).img, g, y, x);
			draw(c, new Images(c.getType()).img, g, y, x);
		} else {
			Boolean wall = c.getType().equals("Wall");
			draw(c, wall ? new Images("Wall").img : new Images("Free").img, g, y, x);
		}
		Boolean b = c.getType().equals("Wall") || c.getType().equals("Free") ? false : true;
		if(b) {
			draw(c, new Images(c.getType()).img, g, y, x);
		}
		if(drawInfo) {
			InfoField f = (InfoField) ((Entity)c).getPreviousCell();
			g.setColor(Color.WHITE);
			g.setFont(new Font("Serif", Font.PLAIN, 25));
			g.drawString(f.getInfoText(), 125, 125);
		}
		y++;
		if(y == viewSize) {
			y = 0;
			x++;
		}
	}
	
	public void draw(Cell c, BufferedImage img, Graphics g, int x, int y) {
		g.drawImage(img, x * tileSize, y * tileSize, null);
	}
	
	public Cell[][] drawView(Cell[][] cells){
		Player p = board.getPlayer();
		Cell[][] newCells = new Cell[viewSize][viewSize];
		for(int x = 0; x < viewSize; x++) {
			for(int y = 0; y < viewSize; y++) {
				newCells[y][x] = new Free(y, x);
			}
		}		
		int lowestX = p.getX() - 4 < 0 ? 0 : p.getX() - 4;
		int lowestY = p.getY() - 4 < 0 ? 0 : p.getY() - 4;
		int highestX = p.getX() + 4 > cells[0].length - 1 ? cells[0].length - 1 : p.getX() + 4;
		int highestY = p.getY() + 4 > cells.length - 1 ? cells.length - 1 : p.getY() + 4;
		
		int inputX = ((p.getX() - 4) * -1) < 0 ? 0 : ((p.getX() - 4) * -1);
		int inputY = ((p.getY() - 4) * -1) < 0 ? 0 : ((p.getY() - 4) * -1);
		
		for(int y = lowestY; y <= highestY; y++) {
			for(int x = lowestX; x <= highestX; x++) {
				newCells[inputY][inputX++] = cells[y][x];
			}
			inputY++;
			inputX = ((p.getX() - 4) * -1) < 0 ? 0 : ((p.getX() - 4) * -1);
		}
		return newCells;
	}
	
	public void makeSounds() {
		HashMap<String, Runnable> sounds = new HashMap<String, Runnable>();
		Stream.of(Sounds.values()).forEach(x->sounds.put(x.name(), ()->x.playSound()));
		board.setSounds(sounds);
		
	}
	
	/**public static void main(String[] args) {
		JFrame j = new JFrame();
		Viewport p = new Viewport(null);
		j.getContentPane().add(p);
		j.setSize(new Dimension(500, 500));
		j.setVisible(true);
	}*/
}
