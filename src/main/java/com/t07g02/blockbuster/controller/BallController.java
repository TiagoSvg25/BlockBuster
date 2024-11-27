package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;

public class BallController extends Controller<Arena>{
    public BallController(Arena model) {
        super(model);
    }

    @Override

    public void step(Game game, KeyStroke key) {
        System.out.println("Tebntou o movimento da bola");
        if (getModel().getBall().getPosition().getX() == 0){
            getModel().getBall().setVelocity_x(-getModel().getBall().getVelocity_x());
        }
        if (getModel().getBall().getPosition().getX() == getModel().getWidth()){
            getModel().getBall().setVelocity_x(-getModel().getBall().getVelocity_x());
        }
        if (getModel().getBall().getPosition().getY() == 0){
            getModel().getBall().setVelocity_y(-getModel().getBall().getVelocity_y());
        }
        if (getModel().getBall().getPosition().getY() == getModel().getHeight()){
            getModel().getBall().setVelocity_y(-getModel().getBall().getVelocity_y());
        }
        getModel().getBall().setPosition(new Position(
                getModel().getBall().getPosition().getX() + getModel().getBall().getVelocity_x(),getModel().getBall().getPosition().getY()));
        getModel().getBall().setPosition(new Position(
                getModel().getBall().getPosition().getX(),getModel().getBall().getPosition().getY() + getModel().getBall().getVelocity_y()));
    }

}
