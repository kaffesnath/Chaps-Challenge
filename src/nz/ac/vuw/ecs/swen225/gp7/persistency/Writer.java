package nz.ac.vuw.ecs.swen225.gp7.persistency;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import nz.ac.vuw.ecs.swen225.gp7.app.Level;
import nz.ac.vuw.ecs.swen225.gp7.domain.*;

/**
 * Contains methods for writing parts of a Level object to an xml file.
 *
 * @author brian
 *
 */
public class Writer {

  /**
   * Writes a Level object to an xml file using a predefined FileWriter.
   *
   * @param writer the FileWriter associated with the file to be saved to
   * @param level the level object to be saved
   * @throws FileWritingException from writeElement
   */
  public void writeFile(FileWriter writer, Level level) throws FileWritingException {
    try {

      writeElement(writer, "root", level, (l) -> {

        writeElement(writer, "time", level.time() + "", (t) -> {
          writer.write(t);
        });
        writeRunnable(writer, "win", level.complete());
        writeRunnable(writer, "lose", level.lost());

        writeElement(writer, "board", l.board(), (b) -> writeBoard(writer, b));

      });
      writer.close();

    } catch (IOException | FileWritingException e) {
      throw new FileWritingException(e.toString());
    }
  }

  /**
   * Writes a GameRunnable object to an xml file.
   *
   * @param writer the FileWriter for the xml file
   * @param tag either "win" or "lose"
   * @param run the GameRunnable to be written
   * @throws FileWritingException from writeElement
   */
  private void writeRunnable(FileWriter writer, String tag, GameRunnable run)
      throws FileWritingException {
    writeElement(writer, tag, run, (r) -> {
      writer.write(r.type());
      if (r.type().equals("level")) {
        writer.write("(" + r.path() + ")");
      }
    });
  }

  private void writeBoard(FileWriter writer, Board board) throws FileWritingException {

    writeElement(writer, "treasure", board.getTreasureChest(), (t) -> writer.write(t + ""));

    List<Key> keys = board.getKeys();
    for (Key key : keys) {
      writeElement(writer, "key", key, (k) -> writer.write(getColour(k.getColour())));
    }

    List<Entity> entities = board.getEntities();
    for (Entity entity : entities) {
      writeElement(writer, "entity", entity, (e) -> {
        if (e instanceof Player) {
          writer.write("player");
        } else {
          writer.write("saw");
          Saw s = (Saw) e;
          if (s.getVertical()) {
            writer.write("v");
          } else {
            writer.write("h");
          }
        }
        writer.write("(" + entity.getX() + ")(" + entity.getY() + ")");
      });
    }

    writeElement(writer, "cells", board.getCells(), (c) -> {
      for (Cell[] row : c) {
        writeElement(writer, "row", row, (r) -> writeRow(writer, r));
      }
    });
  }

  private void writeRow(FileWriter writer, Cell[] row) throws FileWritingException {

    String toWrite = "";

    for (Cell c : row) {
      if (c instanceof Free || c instanceof Entity) {
        toWrite += "f";
      } else if (c instanceof Wall) {
        toWrite += "w";
      } else if (c instanceof Treasure) {
        toWrite += "t";
      } else if (c instanceof ExitLock) {
        toWrite += "l";
      } else if (c instanceof Exit) {
        toWrite += "e";
      } else if (c instanceof Key) {
        toWrite += "k" + getColour(((Key) c).getColour());
      } else if (c instanceof Door) {
        toWrite += "d" + getColour(((Door) c).getColour());
      } else if (c instanceof InfoField) {
        toWrite += "i(" + ((InfoField) c).getInfoText() + ")";
      } else if (c instanceof Ice) {
        toWrite += "c";
      } else if (c instanceof Teleporter) {
        Teleporter t = (Teleporter) c;
        toWrite += "p" + "(" + t.getDestinationX() + ")" + "(" + t.getDestinationY() + ")";
      } else {
        throw new FileWritingException("unknown cell type");
      }
    }

    try {
      writer.write(toWrite);
    } catch (IOException e) {
      throw new FileWritingException("failed to write cell");
    }
  }

  private <T> void writeElement(FileWriter writer, String tag, T t, ElementConsumer<T> c)
      throws FileWritingException {

    try {

      writer.write(FileManager.openTag(tag).toString() + "\n");
      c.accept(t);
      writer.write("\n" + FileManager.closeTag(tag).toString() + "\n");

    } catch (IOException e) {
      throw new FileWritingException("failed to write " + tag);
    }

  }

  /**
   * Translates a Colour object into a character to be written to an xml file.
   *
   * @param c the Colour object to be written
   * @return character the character representing the colour
   * @throws FileWritingException if encounters an unknown colour
   */
  public String getColour(Colour c) throws FileWritingException {
    switch (c) {
      case Red:
        return "r";
      case Green:
        return "g";
      case Blue:
        return "b";
      case Yellow:
        return "y";
      default:
        throw new FileWritingException("expected colour");
    }
  }

}