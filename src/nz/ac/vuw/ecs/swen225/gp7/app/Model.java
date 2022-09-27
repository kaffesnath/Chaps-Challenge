package nz.ac.vuw.ecs.swen225.gp7.app;

import java.util.List;

import nz.ac.vuw.ecs.swen225.gp7.domain.Cell;
import nz.ac.vuw.ecs.swen225.gp7.domain.Entity;

public interface Model{
  List<Entity> entities();
  void remove(Entity e);
  Cell[][] cells(); //board?
  void onGameOver();
  void onNextLevel();

  default void ping(){
    //entities().forEach(e->e.ping(this));
    //var end = entities().stream().noneMatch(e->e instanceof Monster);
    //if(end){ onNextLevel(); }
    }
  }