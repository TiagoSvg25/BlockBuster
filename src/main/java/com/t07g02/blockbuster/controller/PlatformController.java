package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;

public class PlatformController extends Controller<Arena>{
    public PlatformController(Arena model) {
        super(model);
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        int leftBound = getModel().getPosition().getX();
        int rightBound = getModel().getPosition().getX()+getModel().getWidth();
        if (key == null) return;

        else if (key.getKeyType() != null) {

            if (key.getKeyType() == KeyType.ArrowLeft) {
                Position actualPosition = getModel().getPlatform().getPosition();
                Position nextPosition = getModel().getPlatform().getPosition().getLeft();
                if (nextPosition.getX() >= leftBound)
                    getModel().getPlatform().setPosition(nextPosition);
                else{
                    getModel().getPlatform().setPosition(new Position(leftBound, actualPosition.getY()));
                }
            }
            if (key.getKeyType() == KeyType.ArrowRight) {
                Position actualPosition = getModel().getPlatform().getPosition();
                Position nextPosition = getModel().getPlatform().getPosition().getRight();
                if (nextPosition.getX()  + getModel().getPlatform().getSpace_size() <= rightBound)
                    getModel().getPlatform().setPosition(nextPosition);
                else{
                    getModel().getPlatform().setPosition(new Position(actualPosition.getX()+((rightBound-actualPosition.getX())-getModel().getPlatform().getSpace_size()),actualPosition.getY()));
                }
            }
        }
    }


}
