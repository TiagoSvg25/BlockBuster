package com.aor.blockbuster.States;

import com.aor.blockbuster.model.game.arena.Arena;package com.aor.blockbuster.model.game.Game

public abstract class State<T>{
     private final T model;
     private final Controller<T> get_controller;
     private final Viewer<T> getViewer;

     public State(T model){
          this.model = model;
          this.getViewer = getViewer();
          this.get_controller = get_controller();
     }


     public T getModel() {
          return model;
     }

     public abstract Controller<T> getGet_controller();

     public abstract Viewer<T> getGetViewer();
}
