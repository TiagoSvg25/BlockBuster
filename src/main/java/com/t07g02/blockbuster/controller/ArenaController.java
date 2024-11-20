package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.BlockBuster;
import com.t07g02.blockbuster.model.game.arena.Arena;
import com.googlecode.lanterna.input.KeyStroke;

public class ArenaController extends Controller{
    private BallController ballController;
    private PlatformController platformController;

    public ArenaController(Arena model) {
        super(model);
        this.ballController = new BallController(model);
        this.platformController = new PlatformController(model);

    }

    @Override
    public void step(BlockBuster game, KeyStroke key) {
        if(key.getKeyType() == null)
        System.out.println("Step da arena");
        ballController.step(game, null);
        platformController.step(game, key);
    }
}
