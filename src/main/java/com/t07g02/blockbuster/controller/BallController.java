package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.game.arena.Arena;
import com.googlecode.lanterna.input.KeyStroke;

public class BallController extends Controller{
    public BallController(Arena model) {
        super(model);
    }

    @Override
    public void step(Game game, KeyStroke key) {
        System.out.println("Step da bola");
    }
}
