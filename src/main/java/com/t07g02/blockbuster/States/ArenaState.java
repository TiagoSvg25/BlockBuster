package com.t07g02.blockbuster.States;

import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.controller.ArenaController;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.viewer.ArenaViewer;
import com.t07g02.blockbuster.viewer.Viewer;

import java.io.IOException;

public class ArenaState extends State<Arena>{

    public ArenaState(Arena arena){
        super(arena);
    }

    @Override
    public Controller<Arena> getController() {
        return new ArenaController(getModel());
    }

    @Override
    public Viewer<Arena> getViewer() {
        return new ArenaViewer(getModel());
    }

}
