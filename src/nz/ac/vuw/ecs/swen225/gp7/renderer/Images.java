package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public enum Images {
	Free, Wall, InfoField, Ice, Teleporter, Player, Saw, Treasure, 
	R_Key, B_Key, G_Key, Y_Key, ExitLock, 
	G_Door, B_Door, R_Door, Y_Door, Exit;
	
	public final BufferedImage img;
	
	Images(){
		img = load(this.name());
	}
	
	private static BufferedImage load(String name) {
		try {
			return ImageIO.read(Images.class.getResource("imgs\\" + name + "Tile.png"));
		} catch (IOException e) { throw new Error(e);}
	}
}


