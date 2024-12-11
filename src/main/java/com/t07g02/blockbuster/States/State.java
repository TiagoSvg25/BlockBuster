package com.t07g02.blockbuster.States;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.viewer.Viewer;

import java.io.IOException;

public abstract class State<T>{
     private final T model;
     protected final Controller<T> controller;
     protected final Viewer<T> viewer;
     private KeyStroke nextAction;

     public State(T model){
          this.model = model;
          this.viewer = getViewer();
          this.controller = getController();
     }


     public T getModel() {
          return model;
     }

     public abstract Controller<T> getController();

     public abstract Viewer<T> getViewer();

     public KeyStroke getNextAction(Screen screen) throws IOException {
         return screen.pollInput();
     }

     public void step(Game game, Screen screen, long time) throws IOException {
          System.out.println(controller.isVisible());
          if(controller.isVisible()){
               viewer.draw(screen);
          }

          controller.step(game, getNextAction(screen),time);
     }
}
