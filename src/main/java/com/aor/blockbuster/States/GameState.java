package com.aor.blockbuster.States;

import com.aor.blockbuster.model.game.Game;
import com.aor.blockbuster.model.game.arena.Arena;

public class GameState extends State<Game>{

    public GameState(Arena arena){
        super(arena);
    }

    @Override
    public Controller<T> getGet_controller() {
        return null;
    }

    @Override
    public Viewer<T> getGetViewer() {
        return null;
    }
}
