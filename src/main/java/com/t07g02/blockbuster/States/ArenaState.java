package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.ArenaController;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.game.arena.Arena;
import com.t07g02.blockbuster.viewer.ArenaViewer;
import com.t07g02.blockbuster.viewer.Viewer;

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
