package nz.ac.vuw.ecs.swen225.gp7.renderer;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.swing.JPanel;
import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Direction;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;
import nz.ac.vuw.ecs.swen225.gp7.domain.Free;
import nz.ac.vuw.ecs.swen225.gp7.domain.InfoField;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import nz.ac.vuw.ecs.swen225.gp7.domain.Saw;



/**
 * Viewport is the drawing class for Chap's Challenge.

 * @author Nathan Kaffes
 * 
 *         Viewport draws the game into a JPanel. This class paints components
 *         on screen in a 9x9 grid. This class uses the graphics package and
 *         Runnables for sound so that domain can run sounds.
 */
public class Viewport extends JPanel {
  private static final long serialVersionUID = 1L;
  //Constant for tileSize, change to affect game size
  public static final int tileSize = 32;
  public static final int viewSize = 9;
  //x and y positions to draw 9x9 grid
  int xpos = 0;
  int ypos = 0;
  
  private Direction playerDirection = Direction.Down;
  private Direction sawDirection = Direction.Left;
  
  //board state passed through when viewport is created, is a reference 
  private Board board;

  public Viewport(Board b) {
    this.board = b;
    makeSounds();
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    
    //Create 9x9 grid from full board
    Cell[][] cells = drawView(board.getCells());
    //reset x and y positions
    xpos = 0;
    ypos = 0;
    // Draws item in games, entities and items
    Arrays.stream(cells).flatMap(x -> Arrays.stream(x)).forEach(c -> drawItems(c, g));
  }

  /**
   * drawItems draws all items on screen, background and foreground items.

   * @param c   Cell c - Cell is used to define what to draw as it holds a type
   * @param g   Graphics g - Graphics is a class used to draw items on screen
   * 
   *     drawItems takes a Cell and the graphics class to then draw a cell, it has rules for
   *     different cells and draws each cell differently. drawItems calls getImage to get the
   *     BufferedImages used to draw by calling the draw method
   */
  public void drawItems(Cell c, Graphics g) {
    //initialise infoField, if true, draw info on top of map.
    Boolean drawInfo = false;
    if (c instanceof Entity) {
      //cast cell to entity, need this to access information present in entity class
      Entity en = (Entity) c;
      if (en.getPreviousCell().getType().equals("InfoField") && en.getType().equals("Player")) {
        drawInfo = true;
        //draws free tile underneath infoField when standing on it
        draw(c, getImage("Free"), g, ypos, xpos);
      }
      //if not on infofield, draw cell entity is standing on and then the entity
      draw(c, getImage(((Entity) c).getPreviousCell().getType()), g, ypos, xpos);
      if (en instanceof Player) {
        //Draw player based on direction of movement, if none, draw based on previous movement
        Player p = (Player) en;
        if (!p.getDirection().equals(Direction.None)) {
          playerDirection = p.getDirection();
        }
        draw(p, getImage(p.getType() + playerDirection.name()), g, ypos, xpos);
      } else if (en instanceof Saw) {
        Saw s = (Saw) en;
        //draw saw enemy based on movement, if none, draw based on previous movement
        if (!s.getDirection().equals(Direction.None)) {
          sawDirection = s.getDirection();
        }
        draw(s, getImage(s.getType() + sawDirection.name()), g, ypos, xpos);
      }
    } else {
      //if cell is not entity, either draw wall or free tile underneath the item
      Boolean wall = c.getType().equals("Wall");
      draw(c, wall ? getImage("Wall") : getImage("Free"), g, ypos, xpos);
    }
    //if the tile is not wall or free, now draw the tile
    Boolean b = c.getType().equals("Wall") 
        || c.getType().equals("Free") || c instanceof Entity ? false : true;
    if (b) {
      draw(c, getImage(c.getType()), g, ypos, xpos);
    }
    //if standing on infoField, draws info inside infofield last
    if (drawInfo) {
      InfoField f = (InfoField) ((Entity) c).getPreviousCell();
      //create background for text
      g.setColor(Color.BLACK);
      g.fillRect(0, 90, 370, 30);
      //draw text stored in infofield
      g.setColor(Color.WHITE);
      g.setFont(new Font("Serif", Font.PLAIN, 25));
      g.drawString(f.getInfoText(), 10, 110);
    }
    //iterate x and y positions for next tile
    iterate();
  }

  public void draw(Cell c, BufferedImage img, Graphics g, int x, int y) {
    g.drawImage(img, x * tileSize, y * tileSize, tileSize, tileSize, null);
  }
  
  /**
   * Iterate increments the x and y positions to be used in drawing.

   *     Iterate uses the viewSize, eg. 9, to ensure that everything in the 9x9
   *     grid is drawn correctly.
   */
  public void iterate() {
    ypos++;
    if (ypos == viewSize) {
      ypos = 0;
      xpos++;
    }
  }

  /**
   * drawView converts the full board into a 9x9 grid around the player and returns it.

   * @param cells   Cell[] cells - cells houses all the cells on the board
   * @return Cell[] - the 9x9 grid created in this method is returned to paintComponent
   *     to be drawn using drawItems.
   * 
   *     drawView takes the full board and calculates the 9x9 space around the player
   *     to insert into the grid. If any areas are empty they are substituted with fake free
   *     tiles to give the illusion of an infinite and smooth playfield.
   */
  public Cell[][] drawView(Cell[][] cells) {
    //get player as to use as anchor to find bounds of map
    Player p = board.getPlayer();
    //initialise new 9x9 cell, this is where section of map will be slotted in
    Cell[][] newCells = new Cell[viewSize][viewSize];
    //fill 9x9 grid with free tiles
    for (int x = 0; x < viewSize; x++) {
      for (int y = 0; y < viewSize; y++) {
        newCells[y][x] = new Free(y, x);
      }
    }
    //calculate bounds of map based on player position
    int lowestX = p.getX() - 4 < 0 ? 0 : p.getX() - 4;
    int lowestY = p.getY() - 4 < 0 ? 0 : p.getY() - 4;
    int highestX = p.getX() + 4 > cells[0].length - 1 ? cells[0].length - 1 : p.getX() + 4;
    int highestY = p.getY() + 4 > cells.length - 1 ? cells.length - 1 : p.getY() + 4;
    
    //calculate how far the edge of map is skewed
    int inputX = ((p.getX() - 4) * -1) < 0 ? 0 : ((p.getX() - 4) * -1);
    int inputY = ((p.getY() - 4) * -1) < 0 ? 0 : ((p.getY() - 4) * -1);
    
    //start replacing sells in fake 9x9 with board cells
    for (int y = lowestY; y <= highestY; y++) {
      for (int x = lowestX; x <= highestX; x++) {
        newCells[inputY][inputX++] = cells[y][x];
      }
      //iterate values, reset X back to correct skew
      inputY++;
      inputX = ((p.getX() - 4) * -1) < 0 ? 0 : ((p.getX() - 4) * -1);
    }
    return newCells;
  }
  
  /**
   * makeSounds creates a hashMap of runnables that the domain can use to run sounds.

   *     makeSounds creates the hashMap by running a stream through all the values of the
   *     Sounds class and adding them to the hashMap by name along with a runnable, calling
   *     playSound on the value of the Sounds class.
   */
  public void makeSounds() {
    HashMap<String, Runnable> sounds = new HashMap<String, Runnable>();
    Stream.of(Sounds.values()).forEach(x -> sounds.put(x.name(), () -> x.playSound()));
    board.setSounds(sounds);
  }

  /**
   * getImage returns an image based on the name of it.

   * @param name   String name  name defines the name of the image requested.
   * @return BufferedImage  The image object containing the png for the image.

   *     getImage creates a list of all the values in images that match the name
   *     passed through into the method, considering there is one name and there are
   *     no duplicates, the list will be one item long, to find the correct image
   *     a filter is done and the first value is grabbed along with its image stored
   *     inside. This gets the correct image object for each name.
   */
  public BufferedImage getImage(String name) {
    return Stream.of(Images.values()).filter(
        x -> x.name().equals(name)).collect(Collectors.toList()).get(0).img;

  }
  
}
