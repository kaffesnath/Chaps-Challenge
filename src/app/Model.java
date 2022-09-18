package app;

import java.util.List;

import domain.Cell;
import domain.Entity;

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