package nz.ac.vuw.ecs.swen225.gp7.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Board manages the state of the board, it stores the cells of the level and.
 * defines the logic of the game.
 *
 * @author collinnath1
 *
 */
public class Board {

  // list of keys collected
  private List<Key> keys = new ArrayList<Key>();
  private List<Entity> entities;
  private Cell[][] cells;
  private Runnable doGameOver;
  private Runnable doNextLevel;
  private Map<String, Runnable> sounds;

  private int totalTreasure;
  // number of treasure collected
  private int treasureChest = 0;

  private Optional<Entity> player = null;

  /**
   * Constructor for the board object, sets all the cells.
   *
   * @param totalTreasure     - the number of treasure on the board
   * @param board             - the array of cells to act as the board
   * @param entities          - a list of entities on the board
   * @param keysCollected     - the number of keys already collected on this board
   * @param treasureCollected - the number of treasure already
   */
  public Board(int totalTreasure, Cell[][] board, List<Entity> entities, List<Key> keysCollected,
      int treasureCollected) {
    cells = board;
    this.entities = entities;
    this.totalTreasure = totalTreasure;
    this.keys.addAll(keysCollected);
    this.treasureChest = treasureCollected;

    // Checking For Invalid Player
    player = entities.stream().filter(s -> s instanceof Player).reduce((x, y) -> {
      throw new IllegalArgumentException("More than one player");
    });
    if (player.isEmpty()) {
      throw new IllegalArgumentException("Need a player");
    }

    cells[getPlayer().getY()][getPlayer().getX()] = player.get();

    // Post condition check to make sure that the total Treasure on board matches

    assert totalTreasure - treasureCollected == countTreasure();
  }

  /**
   * Return the player on the board.
   *
   * @return player optional
   */
  public Player getPlayer() {
    return (Player) player.get();
  }

  /**
   * adds a key to the list.
   *
   * @param key - the key to be added
   */
  public void addKey(Key key) {
    keys.add(key);
  }

  /**
   * Get the list of keys player has collected.
   *
   * @return current collected keys on board
   */
  public List<Key> getKeys() {
    return keys;
  }

  /**
   * Method to set the Cell given to a Free Cell.
   *
   * @param cell - cell to be switched
   */
  public void setFreeCell(Cell cell) {
    cells[cell.getY()][cell.getX()] = new Free(cell.getY(), cell.getX());
  }

  /**
   * Method to run a gameover action.
   */
  public void doGameOver() {
    if (doGameOver != null) {
      doGameOver.run();
    }
  }

  /**
   * Set the Game State of the board e.g. running, doNextLevel, doGameOver
   *
   * @param gameState - String that specifies the current game state
   */
  public void setGameOver(Runnable gameState) {
    this.doGameOver = gameState;
  }

  /**
   * Method to run the nextlevel action.
   */
  public void doNextLevel() {
    if (doNextLevel != null) {
      doNextLevel.run();
    }
  }

  /**
   * Set the Game State of the board e.g. running, doNextLevel, doGameOver
   *
   * @param gameState - String that specifies the current game state
   */
  public void setNextLevel(Runnable gameState) {
    this.doNextLevel = gameState;
  }

  /**
   * Apply a game movement to the board.
   * 
   */
  public void ping() {
    entities.forEach(x -> {
      // entity performs an action
      x.act(this);
      System.out.println("Player y: "+ x.getY());
      // get the next cell that the player is going to move onto
      Cell nextPosition = cells[x.getY() + x.getDirection().getY()][x.getX() 
                                                                    + x.getDirection().getX()];
      // Pre-Condition Checks
      if (nextPosition == null) {
        nextPosition = cells[x.getY()][x.getX()];
      }
      try {
        if (nextPosition.canMoveOn(this, x) == false) {
          throw new IllegalArgumentException("Player cannot move onto the " 
        + nextPosition.getType() + " Cell");
        }
      } catch (Exception e) {
        nextPosition = cells[x.getY()][x.getX()];
      }

      // perform action of the next cell
      nextPosition = nextPosition.act(this);
      // move cells on the board
      cells[x.getY()][x.getX()] = x.getPreviousCell();
      x.setPreviousCell(cells[nextPosition.getY()][nextPosition.getX()]); 
      // set the previous cell to what is at the
      // nextPosition
      x.setPosition(nextPosition.getY(), nextPosition.getX());
      cells[nextPosition.getY()][nextPosition.getX()] = x;

    });
  }

  /**
   * create a representation of the board in string format.
   * 
   */
  public String toString() {
    String board = "";
    for (int i = 0; i < cells.length; i++) {
      for (int j = 0; j < cells[i].length; j++) {
        Cell cell = cells[i][j];
        if (cell != null) {
          board += cell;
        } else {
          board += " ";
        }
      }
      board += "\n";
    }
    return board;
  }

  /**
   * Get the board of cells.
   *
   * @return cells - 2d array holding the cells for the board
   */
  public Cell[][] getCells() {
    return this.cells;
  }

  /**
   * Return immutable copy of the entities list.
   *
   * @return copy of entities list
   */
  public List<Entity> getEntities() {
    return List.copyOf(entities);
  }

  /**
   * Count the number of treasure left on the board.
   *
   * @return int the number of treasure
   */
  public int countTreasure() {
    return (int) Arrays.stream(cells).flatMap(Arrays::stream)
        .filter(x -> x instanceof Treasure).count();
  }

  /**
   * Get the total treasure collected in the game.
   *
   * @return int the number of treasure
   */
  public int getTreasureChest() {
    return this.treasureChest;
  }

  /**
   * Add a treasure to the treasure chest.
   * 
   */
  public void addTreasure() {
    this.treasureChest++;
  }

  /**
   * get the total treasure of the game.
   *
   * @return int the total amount of treasure available in this level.
   */
  public int getTotalTreasure() {
    return this.totalTreasure;
  }

  /**
   * Set Sounds will create the hashmaps of sounds used.
   *
   * @param sounds - A map of sounds used in the game.
   */
  public void setSounds(HashMap<String, Runnable> sounds) {
    this.sounds = sounds;
  }

  /**
   * Play sound will play the sound given.
   *
   * @param sound the name of the sound to be played
   */
  public void playSound(String sound) {
    if (sounds != null && sounds.containsKey(sound)) {
      sounds.get(sound).run();
    }
  }

}
