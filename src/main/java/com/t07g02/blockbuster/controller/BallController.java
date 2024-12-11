package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.MenuLoserState;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.model.menu.MenuLoser;

public class BallController extends Controller<Arena> {
    private final int VERTICAL = 0;
    private final int HORIZONTAL = 1;
    private long timing;
    private int speed;
    public BallController(Arena model) {
        super(model);
        timing = 0;
        speed = 15;
    }

    @Override


    public void step(Game game, KeyStroke key, long time) {
        if (time - timing >= speed * getModel().getBall().getVelocity_mod()) {
            boundsCollision(game);
            platformCollision();
            getModel().getBall().setPosition(new Position(
                    getModel().getBall().getPosition().getX() + getModel().getBall().getVelocity_x(),
                    getModel().getBall().getPosition().getY() + getModel().getBall().getVelocity_y()));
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
            ball.setVelocity_x(-4);
            ball.setVelocity_y((-1));
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + div) && ball_pos.getX() <= plat_pos.getX() + 2*div){
            ball.setVelocity_x(-1);
            ball.setVelocity_y(-1);
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + 2*div) && ball_pos.getX() <= plat_pos.getX() + 3*div){
            ball.setVelocity_x(1);
            ball.setVelocity_y(-1);
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + 3*div) && ball_pos.getX() <= plat_pos.getX() + plat_size){
            ball.setVelocity_x(4);
            ball.setVelocity_y(-1);
        }

        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + 3*div) && ball_pos.getX() <= plat_pos.getX() + plat_size){
            ball.setVelocity_x(4);
            ball.setVelocity_y(-1);
        }

    }



    private void boundsCollision(Game game) {
        if (getModel().getBall().getPosition().getY() >= getModel().getHeight()) {
            game.setState(new MenuLoserState(new MenuLoser()));
        }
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
