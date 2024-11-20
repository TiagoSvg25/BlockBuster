package com.t07g02.blockbuster.States;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.BlockBuster;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.viewer.Viewer;

import java.io.IOException;

public abstract class State<T>{
     private final T model;
     private final Controller<T> controller;
     private final Viewer<T> viewer;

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
         return screen.readInput();
     }

     public void step(BlockBuster blockBuster,Screen screen) throws IOException {
          viewer.draw(screen);
          KeyStroke key = getNextAction(screen);

          if(key!=null){
               controller.step(blockBuster, key);
          }
     }
}
