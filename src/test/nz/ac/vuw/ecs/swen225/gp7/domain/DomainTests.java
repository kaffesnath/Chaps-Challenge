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
import nz.ac.vuw.ecs.swen225.gp7.domain.Key;
import nz.ac.vuw.ecs.swen225.gp7.domain.Player;
import nz.ac.vuw.ecs.swen225.gp7.domain.Treasure;
import nz.ac.vuw.ecs.swen225.gp7.domain.Wall;
import nz.ac.vuw.ecs.swen225.gp7.domain.InfoField;

public class DomainTests {
	
	//Testing the test
	@Test public void testValid_01() {
		String expectedOutput = "___#\n"
							+ " bP \n"
							+ "r _ \n";
		
		try {
			Cell[][] cells = new Cell[3][4];
			cells[0][1] = new Key(0, 1, Colour.Red);
			cells[1][1] = new Key(1, 1, Colour.Blue);		
			cells[0][2] = new Key(0, 2, Colour.Blue);
			cells[2][0] = new Key(2, 0, Colour.Red);
			cells[0][3] = new Wall(0, 3);
			cells[1][2] = new Free(1, 2);
			cells[2][2] = new Door(2, 2, Colour.Blue);
			
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			for(int i = 0; i < 2; i++) {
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
	
	@Test public void tooManyPlayer() {
		try {
			Cell[][] cells = new Cell[3][4];
			
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0)), new Player(1,0, new Free(1, 0))), List.of(), 0);
			fail("test failed because there are too many players");
		} catch (Exception e) {
			return;
		}
	}
	@Test public void noPlayer() {
		try {
			Cell[][] cells = new Cell[3][4];
			
			Board board = new Board(0, cells, List.of(), List.of(), 0);
			fail("test failed because there are no players");
		} catch (Exception e) {
			return;
		}
	}
	@Test public void playerHitWall() {
		String expectedOutput = "P#B\n";
		try {
			Cell[][] cells = new Cell[1][3];
			cells[0][1] = new Wall(0, 1);
			cells[0][2] = new Door(0, 2, Colour.Blue);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because invalid input");
		}
	}
	
	@Test public void playerMoveNull() {
		String expectedOutput = "P B\n";
		try {
			Cell[][] cells = new Cell[1][3];
			cells[0][2] = new Door(0, 2, Colour.Blue);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			return;
		}
	}
	@Test public void loseKey() {
		String expectedOutput = "__P\n";
		try {
			Cell[][] cells = new Cell[1][3];
			Key key = new Key(0, 1, Colour.Blue);
			cells[0][1] = key;
			cells[0][2] = new Door(0, 2, Colour.Blue);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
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
	
	@Test public void noKeyDoor() {
		String expectedOutput = "PB\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new Door(0, 1, Colour.Blue);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because player doesn't have the correct key");
		}
	}
	
	@Test public void CollectTreasure() {
		String expectedOutput = "_P\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new Treasure(0, 1);
			Board board = new Board(1, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
			assertEquals(board.getTreasureChest(), 1);
		} catch (Exception e) {
			fail("test failed because player doesn't collect the treasure");
		}
	}
	
	@Test public void TreasureToFree() {
		String expectedOutput = "P_\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new Treasure(0, 1);
			Board board = new Board(1, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			board.getPlayer().setDirection(Direction.Left);
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because treasure didn't become free");
		}
	}
	
	@Test public void canExit() {
		String expectedOutput = "__P\n";
		try {
			Cell[][] cells = new Cell[1][3];
			cells[0][1] = new Treasure(0, 1);
			cells[0][2] = new ExitLock(0, 2);
			Board board = new Board(1, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because player can't enter exitlock");
		}
	}
	
	@Test public void cannotExit() {
		String expectedOutput = "_PLT\n";
		try {
			Cell[][] cells = new Cell[1][4];
			cells[0][1] = new Free(0, 1);
			cells[0][2] = new ExitLock(0, 2);
			cells[0][3] = new Treasure(0, 3);
			Board board = new Board(1, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because player entered exitlock");
		}
	}
	@Test public void ExitLevel() {
		String expectedOutput = "_P\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new Exit(0, 1);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because player isn't in exit state");
		}
	}
	
	@Test public void InfoField() {
		String expectedOutput = "_P\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new InfoField(0, 1, "HINT");
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.ping();
			assertEquals(expectedOutput, board.toString());
			assertEquals(board.getInfo(), "HINT");
		} catch (Exception e) {
			fail("test failed because player isn't in exit state");
		}
	}
	
	@Test public void ExitLevel2() {
		String expectedOutput = "_P\n";
		try {
			Cell[][] cells = new Cell[1][2];
			cells[0][1] = new Exit(0, 1);
			Board board = new Board(0, cells, List.of(new Player(0,0, new Free(0, 0))), List.of(), 0);
			board.getPlayer().setDirection(Direction.Right);
			board.setNextLevel(()-> System.out.println("NextLevel"));
			board.ping();
			assertEquals(expectedOutput, board.toString());
		} catch (Exception e) {
			fail("test failed because player isn't in exit state");
		}
	}
}
