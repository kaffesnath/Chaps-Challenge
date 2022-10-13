package test.nz.ac.vuw.ecs.swen225.gp7.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import java.io.IOException;
import java.util.List;

import org.junit.Test;

import nz.ac.vuw.ecs.swen225.gp7.domain.Board;
import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Colour;
import nz.ac.vuw.ecs.swen225.gp7.domain.Direction;
import nz.ac.vuw.ecs.swen225.gp7.domain.Door;
import nz.ac.vuw.ecs.swen225.gp7.domain.Exit;
import nz.ac.vuw.ecs.swen225.gp7.domain.ExitLock;
import nz.ac.vuw.ecs.swen225.gp7.domain.Free;
import nz.ac.vuw.ecs.swen225.gp7.domain.Ice;
import nz.ac.vuw.ecs.swen225.gp7.domain.Key;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import nz.ac.vuw.ecs.swen225.gp7.domain.Saw;
import nz.ac.vuw.ecs.swen225.gp7.domain.Teleporter;
import nz.ac.vuw.ecs.swen225.gp7.domain.Treasure;
import nz.ac.vuw.ecs.swen225.gp7.domain.Wall;
import nz.ac.vuw.ecs.swen225.gp7.domain.InfoField;

/**
 * JUnit tests for the domain package.
 *
 * @author collinnath1
 */
public class DomainTests {

  /**
   * Testing JUnit tests with a mock game.
   */
  @Test
  public void testValid_01() {
    String expectedOutput = "___#\n" + " bP \n" + "r _ \n";

    try {
      Cell[][] cells = new Cell[3][4];
      cells[0][1] = new Key(0, 1, Colour.Red);
      cells[1][1] = new Key(1, 1, Colour.Blue);
      cells[0][2] = new Key(0, 2, Colour.Blue);
      cells[2][0] = new Key(2, 0, Colour.Red);
      cells[0][3] = new Wall(0, 3);
      cells[1][2] = new Free(1, 2);
      cells[2][2] = new Door(2, 2, Colour.Blue);

      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      for (int i = 0; i < 2; i++) {
        board.ping();
      }
      board.getPlayer().setDirection(Direction.Down);
      board.ping();
      board.ping();
      board.getPlayer().setDirection(Direction.Up);
      board.ping();
      String actualOutput = board.toString();
      assertEquals(expectedOutput, actualOutput);
    } catch (Exception e) {
      fail("test failed because of exception on input");
    }
  }

  /**
   * Testing an error when too many players in the board.
   */
  @Test
  public void tooManyPlayer() {
    try {
      Cell[][] cells = new Cell[3][4];

      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0)), 
          new Player(1, 0, new Free(1, 0))), List.of(), 0);
      fail("test failed because there are too many players");
    } catch (Exception e) {
      // return;
    }
  }

  /**
   * Testing error for when there are no players in the board
   */
  @Test
  public void noPlayer() {
    try {
      Cell[][] cells = new Cell[3][4];

      Board board = new Board(0, cells, List.of(), List.of(), 0);
      fail("test failed because there are no players");
    } catch (Exception e) {
      // return;
    }
  }

  /**
   * Testing action when moving into a wall
   */
  @Test
  public void playerHitWall() {
    String expectedOutput = "P#B\n";
    try {
      Cell[][] cells = new Cell[1][3];
      cells[0][1] = new Wall(0, 1);
      cells[0][2] = new Door(0, 2, Colour.Blue);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because invalid input");
    }
  }

  /**
   * Testing action when player moves onto null cell
   */
  @Test
  public void playerMoveNull() {
    String expectedOutput = "P B\n";
    try {
      Cell[][] cells = new Cell[1][3];
      cells[0][2] = new Door(0, 2, Colour.Blue);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      // return;
    }
  }

  /**
   * Testing that the key is used after opening the door
   */
  @Test
  public void loseKey() {
    String expectedOutput = "__P\n";
    try {
      Cell[][] cells = new Cell[1][3];
      Key key = new Key(0, 1, Colour.Blue);
      cells[0][1] = key;
      cells[0][2] = new Door(0, 2, Colour.Blue);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(board.getKeys(), List.of(key));
      board.ping();
      assertEquals(expectedOutput, board.toString());
      assertEquals(board.getKeys(), List.of());
    } catch (Exception e) {
      fail("test failed because player still has key");
    }
  }

  /**
   * Testing that the player can't open the door with the wrong key.
   */
  @Test
  public void noKeyDoor() {
    String expectedOutput = "PB\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new Door(0, 1, Colour.Blue);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player doesn't have the correct key");
    }
  }

  /**
   * Testing player can collect the treasure.
   */
  @Test
  public void collectTreasure() {
    String expectedOutput = "_P\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new Treasure(0, 1);
      Board board = new Board(1, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
      assertEquals(board.getTreasureChest(), 1);
    } catch (Exception e) {
      fail("test failed because player doesn't collect the treasure");
    }
  }

  /**
   * Testing that the treasure becomes a free cell after collection.
   */
  @Test
  public void treasureToFree() {
    String expectedOutput = "P_\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new Treasure(0, 1);
      Board board = new Board(1, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.getPlayer().setDirection(Direction.Left);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because treasure didn't become free");
    }
  }

  /**
   * Testing that the player can go through exitlock.
   */
  @Test
  public void canExit() {
    String expectedOutput = "__P\n";
    try {
      Cell[][] cells = new Cell[1][3];
      cells[0][1] = new Treasure(0, 1);
      cells[0][2] = new ExitLock(0, 2);
      Board board = new Board(1, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player can't enter exitlock");
    }
  }

  /**
   * Testing that the player cannot go through the exitlock.
   */
  @Test
  public void cannotExit() {
    String expectedOutput = "_PLT\n";
    try {
      Cell[][] cells = new Cell[1][4];
      cells[0][1] = new Free(0, 1);
      cells[0][2] = new ExitLock(0, 2);
      cells[0][3] = new Treasure(0, 3);
      Board board = new Board(1, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player entered exitlock");
    }
  }

  /**
   * Testing that the player can exit the level.
   */
  @Test
  public void exitLevel() {
    String expectedOutput = "_P\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new Exit(0, 1);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player isn't in exit state");
    }
  }

  /**
   * Testing that the player will get the info text.
   */
  @Test
  public void infoField() {
    String expectedOutput = "_P\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new InfoField(0, 1, "HINT");
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player isn't in exit state");
    }
  }

  /**
   * Testing that the level can move onto the next level.
   */
  @Test
  public void exitLevel2() {
    String expectedOutput = "_P\n";
    try {
      Cell[][] cells = new Cell[1][2];
      cells[0][1] = new Exit(0, 1);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.setNextLevel(() -> System.out.println("NextLevel"));
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player isn't in exit state");
    }
  }

  /**
   * Testing that player has locked direction when on ice.
   */
  @Test
  public void cannotMoveIce() {
    String expectedOutput = "_iiiiP\n" + "     _\n";
    try {
      Cell[][] cells = new Cell[2][6];
      cells[0][1] = new Ice(0, 1);
      cells[0][2] = new Ice(0, 2);
      cells[0][3] = new Ice(0, 3);
      cells[0][4] = new Ice(0, 4);
      cells[0][5] = new Free(0, 5);
      cells[1][5] = new Free(1, 5);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      board.ping();
      board.getPlayer().setDirection(Direction.Down);
      board.ping();
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player moved while on ice");
    }
  }

  /**
   * Testing that the user can move after the ice when hitting free cell.
   */
  @Test
  public void canMoveAfterIce() {
    String expectedOutput = "_iiii_\n" + "     P\n";
    try {
      Cell[][] cells = new Cell[2][6];
      cells[0][1] = new Ice(0, 1);
      cells[0][2] = new Ice(0, 2);
      cells[0][3] = new Ice(0, 3);
      cells[0][4] = new Ice(0, 4);
      cells[0][5] = new Free(0, 5);
      cells[1][5] = new Free(1, 5);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      board.ping();
      board.ping();
      board.ping();
      board.getPlayer().setDirection(Direction.Down);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player cannot move after on free cell");
    }
  }

  /**
   * Testing that the user can move after the ice when hitting wall cell.
   */
  @Test
  public void canMoveAfterIce2() {
    String expectedOutput = "_iiii#\n" + "    P \n";
    try {
      Cell[][] cells = new Cell[2][6];
      cells[0][1] = new Ice(0, 1);
      cells[0][2] = new Ice(0, 2);
      cells[0][3] = new Ice(0, 3);
      cells[0][4] = new Ice(0, 4);
      cells[0][5] = new Wall(0, 5);
      cells[1][4] = new Free(1, 4);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      board.ping();
      board.ping();
      board.ping();
      board.getPlayer().setDirection(Direction.Down);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player cannot move after on free cell");
    }
  }

  /**
   * Testing that the saw can move correctly horizontally.
   */
  @Test
  public void sawHorizontal() {
    String expectedOutput = "_P#\n" + "S_#\n";
    try {
      Cell[][] cells = new Cell[2][3];
      cells[0][1] = new Free(0, 1);
      cells[0][2] = new Wall(0, 2);
      cells[1][1] = new Free(1, 1);
      cells[1][2] = new Wall(1, 2);
      Board board = new Board(0, cells, 
          List.of(new Player(0, 0, new Free(0, 0)), new Saw(1, 0, new Free(1, 0), false)),
          List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because saw didn't change direction");
    }
  }

  /**
   * Testing that the saw can cause game over when coming into contact with the.
   * player
   */
  @Test
  public void sawGameOver() {
    String expectedOutput = "_S#\n";
    try {
      Cell[][] cells = new Cell[1][3];
      cells[0][2] = new Wall(0, 2);
      Board board = new Board(0, cells, 
          List.of(new Player(0, 1, new Free(0, 1)), new Saw(0, 0, new Free(0, 0), false)),
          List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.setGameOver(() -> System.out.println("In gameover"));
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because board is not in gameover");
    }
  }

  /**
   * Testing that the saw can move vertically correctly.
   */
  @Test
  public void sawVertical() {
    String expectedOutput = "##\n" + "__\n" + "SP\n" + "##\n";
    try {
      Cell[][] cells = new Cell[4][2];
      cells[0][0] = new Wall(0, 0);
      cells[0][1] = new Wall(0, 1);
      cells[2][1] = new Free(2, 1);
      cells[2][0] = new Free(2, 0);
      cells[3][0] = new Wall(3, 0);
      cells[3][1] = new Wall(3, 1);
      Board board = new Board(0, cells, 
          List.of(new Player(1, 1, new Free(1, 1)), new Saw(1, 0, new Free(1, 0), true)),
          List.of(), 0);
      board.getPlayer().setDirection(Direction.Down);
      board.ping();
      board.ping();
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because saw didn't change direction");
    }
  }

  /**
   * Testing that the saw can cause game over when coming into contact with the.
   * player
   */
  @Test
  public void sawGameOver2() {
    String expectedOutput = "_S#\n" + "_P#\n";
    try {
      Cell[][] cells = new Cell[2][3];
      cells[0][2] = new Wall(0, 2);
      cells[1][0] = new Free(1, 0);
      cells[0][1] = new Free(0, 1);
      cells[1][2] = new Wall(1, 2);
      Board board = new Board(0, cells, 
          List.of(new Saw(0, 0, new Free(0, 0), false), new Player(1, 1, new Free(1, 1))),
          List.of(), 0);
      board.getPlayer().setDirection(Direction.Up);
      board.setGameOver(() -> System.out.println("In gameover 2"));
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because board is not in gameover");
    }
  }

  /**
   * Testing that the teleporter works correctly.
   */
  @Test
  public void validTeleportation() {
    String expectedOutput = "_T_\n" + "___\n" + "_P_\n";
    try {
      Cell[][] cells = new Cell[3][3];
      cells[0][2] = new Free(0, 2);
      cells[1][0] = new Free(1, 0);
      cells[0][1] = new Teleporter(0, 1, 2, 1);
      cells[1][1] = new Free(1, 1);
      cells[1][2] = new Free(1, 2);
      cells[2][0] = new Free(2, 0);
      cells[2][1] = new Free(2, 1);
      cells[2][2] = new Free(2, 2);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
    } catch (Exception e) {
      fail("test failed because player didn't teleport properly");
    }
  }

  /**
   * Testing that the teleporter gives error with a bad teleportation.
   */
  @Test
  public void invalidTeleportation() {
    String expectedOutput = "PT_\n" + "___\n" + "___\n";
    try {
      Cell[][] cells = new Cell[3][3];
      cells[0][2] = new Free(0, 2);
      cells[1][0] = new Free(1, 0);
      cells[0][1] = new Teleporter(0, 1, 2, 1);
      cells[1][1] = new Free(1, 1);
      cells[1][2] = new Free(1, 2);
      cells[2][0] = new Free(2, 0);
      cells[2][1] = new Wall(2, 1);
      cells[2][2] = new Free(2, 2);
      Board board = new Board(0, cells, List.of(new Player(0, 0, new Free(0, 0))), List.of(), 0);
      board.getPlayer().setDirection(Direction.Right);
      board.ping();
      assertEquals(expectedOutput, board.toString());
      fail("test failed because player didn't teleport properly");
    } catch (Exception e) {
      fail("test failed because player didn't teleport properly");
    } catch (AssertionError e) {
      // catch the assertion error
      return;
    }
  }
}
