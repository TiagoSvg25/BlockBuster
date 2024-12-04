package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;

public class ArenaController extends Controller<Arena>{
    private BallController ballController;
    private PlatformController platformController;

    public ArenaController(Arena model) {
        super(model);
        this.ballController = new BallController(model);
        this.platformController = new PlatformController(model);

    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key == null) ballController.step(game, null, time);
        else {

            ballController.step(game,null, time);
            platformController.step(game, key, time);
        }
    }
}
