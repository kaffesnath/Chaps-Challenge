package nz.ac.vuw.ecs.swen225.gp7.persistency;

import java.io.IOException;

interface ElementConsumer<T> {
    public void accept(T t) throws FileWritingException, IOException;
  }