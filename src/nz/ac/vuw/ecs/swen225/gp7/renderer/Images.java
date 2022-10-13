package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Images is an enum that houses all the images used in the game.

 * @author Nathan Kaffes
 * 
 *     Images is an enum that stores all Images, the enum loads the image on initialisation
 *     using the load() method. The name stored as the value in the enum is used to get 
 *     the correct file during loading.
 */
public enum Images {
  Free, Wall, InfoField, Ice, Teleporter, 
  PlayerLeft, PlayerRight, PlayerDown, PlayerUp,
  SawLeft, SawRight, Treasure, R_Key, B_Key, G_Key, Y_Key,
  ExitLock, G_Door, B_Door, R_Door, Y_Door, Exit;

  public final BufferedImage img;

  Images() {
    img = load(this.name());
  }

  private static BufferedImage load(String name) {
    try {
      //load image using name from imgs directory
      return ImageIO.read(Images.class.getResource("imgs\\" + name + "Tile.png"));
    } catch (IOException e) {
      throw new Error(e);
    }
  }
}
