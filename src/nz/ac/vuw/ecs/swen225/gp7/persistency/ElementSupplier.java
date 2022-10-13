package nz.ac.vuw.ecs.swen225.gp7.persistency;

interface ElementSupplier<T> {
    public T get() throws FileFormatException;
  }
  