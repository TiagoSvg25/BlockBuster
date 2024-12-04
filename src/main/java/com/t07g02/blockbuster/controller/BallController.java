package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.model.game.elements.Ball;

public class BallController extends Controller<Arena> {
    private long timing;
    private int speed;
    public BallController(Arena model) {
        super(model);
        timing = 0;
        speed = 30;
    }

    @Override


    public void step(Game game, KeyStroke key, long time) {
        if (time - timing >= speed * getModel().getBall().getVelocity_mod()) {
            boundsCollision();
            platformCollision();
            getModel().getBall().setPosition(new Position(
                    getModel().getBall().getPosition().getX() + getModel().getBall().getVelocity_x(), getModel().getBall().getPosition().getY()));
            getModel().getBall().setPosition(new Position(
                    getModel().getBall().getPosition().getX(), getModel().getBall().getPosition().getY() + getModel().getBall().getVelocity_y()));
            timing = time;
        }

    }
    private void platformCollision() {
        Ball ball = getModel().getBall();
        Position ball_pos = ball.getPosition();
        Position plat_pos = getModel().getPlatform().getPosition();
        int plat_size = getModel().getPlatform().getSpace_size();
        int div = plat_size / 4;

        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() >= plat_pos.getX() && ball_pos.getX() <= plat_pos.getX() + div){
            if (ball.getVelocity_x() > 0) ball.setVelocity_x(ball.getVelocity_x());
            ball.setVelocity_y((-ball.getVelocity_y()));
        }

        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + plat_size - div) && ball_pos.getX() <= plat_pos.getX() + plat_size){
            if (ball.getVelocity_x() < 0) ball.setVelocity_x(-ball.getVelocity_x());
            ball.setVelocity_y((-ball.getVelocity_y()));
        }

    }


    private void boundsCollision() {
        if (getModel().getBall().getPosition().getX() > 0) {
            getModel().getBall().setVelocity_x(-getModel().getBall().getVelocity_x());
        }
        if (getModel().getBall().getPosition().getX() < getModel().getWidth()) {
            getModel().getBall().setVelocity_x(-getModel().getBall().getVelocity_x());
        }
        if (getModel().getBall().getPosition().getY() > 0) {
            getModel().getBall().setVelocity_y(-getModel().getBall().getVelocity_y());
        }
        if (getModel().getBall().getPosition().getY() < getModel().getHeight()) {
            getModel().getBall().setVelocity_y(-getModel().getBall().getVelocity_y());
        }
    }

}
