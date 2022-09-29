package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Images {
	
	public final BufferedImage img;
	
	Images(String name){
		img = load(name);
	}
	
	private static BufferedImage load(String name) {
		System.out.println("img\\" + name + "Tile.png");
		try {
			return ImageIO.read(Images.class.getResource("imgs\\" + name + "Tile.png"));
		} catch (IOException e) { throw new Error(e);}
	}
}


