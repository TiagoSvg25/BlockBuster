package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuLoserState;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.menu.MenuLoser;

public class BallController extends Controller<Arena> {
    private final int VERTICAL = 0;
    private final int HORIZONTAL = 1;
    private boolean ballVisible;
    private long timing;
    private int speed;
    private int graceTime;
    private long gracetimeStart;
    private long powerTime;
    private long powerTimeStart;
    public BallController(Arena model) {
        super(model);
        timing = 0;
        gracetimeStart = System.currentTimeMillis();
        powerTimeStart = -1;
        ballVisible = false;
        speed = 21;
        graceTime = 1000;
        powerTime = 4000;
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {

        Ball ball = getModel().getBall();
        if (gracetimeStart > 0 && (time - gracetimeStart < graceTime)) {
            ball.setPosition(getModel().getPlatform().getPosition().getX()+getModel().getPlatform().getSpace_size()/2,ball.getPosition().getY());
            ballVisible = (time - gracetimeStart) / 200 % 2 == 0;
            return;
        }

        if (gracetimeStart > 0 && (time - gracetimeStart >= graceTime)) {
            gracetimeStart = -1;
            ballVisible = true;
        }
        if(ball.isPowerBall() && ball.isPowerBallFlag()){
            powerTimeStart = System.currentTimeMillis();
            ball.setPowerBallFlag(false);
        }
        if (powerTimeStart > 0 && (time - powerTimeStart >= powerTime)) {
            powerTime = -1;
            ball.setPowerBall(false);
        }

        if (time - timing >= speed * ball.getVelocity_mod() - 6 * (ball.getVelocity_mod())-1) {


            Position nextPosition = new Position(ball.getPosition().getX() + ball.getVelocity_x(),ball.getPosition().getY() + ball.getVelocity_y());
            correctSetPosition(ball.getPosition(),nextPosition);
            platformCollision();
            boundsCollision(game);
            timing = time;
        }
    }

    private void correctSetPosition(Position currentPosition, Position nextPosition){
        Ball ball = getModel().getBall();
        int leftBound = getModel().getPosition().getX()-1;
        int rightBound = getModel().getPosition().getX()+getModel().getWidth()-1;
        int upperBound = getModel().getPosition().getY()-1;
        if(nextPosition.getX()<rightBound && nextPosition.getX() > leftBound && nextPosition.getY()>upperBound){
            ball.setPosition(nextPosition);
        }
        else{
            if(nextPosition.getX()<=leftBound){
                ball.setPosition(leftBound+1,nextPosition.getY());
            }
            if(nextPosition.getX()>=rightBound){
                ball.setPosition(rightBound-1,nextPosition.getY());
            }
            if(nextPosition.getY()<=upperBound) {
                ball.setPosition(nextPosition.getX(), upperBound + 1);
            }
        }
    }

    private void powerTimeControl(Ball ball, long time){
        if(ball.isPowerBall() && ball.isPowerBallFlag()){
            powerTimeStart = System.currentTimeMillis();
            ball.setPowerBallFlag(false);
        }
        if (powerTimeStart > 0 && (time - powerTimeStart >= powerTime)) {
            powerTime = -1;
            ball.setPowerBall(false);
        }
    }

    private void graceTimeControl(Ball ball, long time){
        if (gracetimeStart > 0 && (time - gracetimeStart < graceTime)) {
            ball.setPosition(getModel().getPlatform().getPosition().getX()+getModel().getPlatform().getSpace_size()/2,ball.getPosition().getY());
            ballVisible = (time - gracetimeStart) / 200 % 2 == 0;
            return;
        }

        if (gracetimeStart > 0 && (time - gracetimeStart >= graceTime)) {
            gracetimeStart = -1;
            ballVisible = true;
        }
    }
    private void platformCollision() {
        Ball ball = getModel().getBall();
        Position ball_pos = ball.getPosition();
        Position plat_pos = getModel().getPlatform().getPosition();
        int plat_size = getModel().getPlatform().getSpace_size();
        int div = plat_size / 4;

        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() >= plat_pos.getX() && ball_pos.getX() <= plat_pos.getX() + div) {
            ball.setVelocity_x(-4);
            ball.setVelocity_y(-1);
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + div) && ball_pos.getX() <= plat_pos.getX() + 2 * div) {
            ball.setVelocity_x(-1);
            ball.setVelocity_y(-1);
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + 2 * div) && ball_pos.getX() <= plat_pos.getX() + 3 * div) {
            ball.setVelocity_x(1);
            ball.setVelocity_y(-1);
        }
        if (ball_pos.getY() == plat_pos.getY() && ball_pos.getX() > (plat_pos.getX() + 3 * div) && ball_pos.getX() <= plat_pos.getX() + plat_size) {
            ball.setVelocity_x(4);
            ball.setVelocity_y(-1);
        }
    }

    private void boundsCollision(Game game) {
        Ball ball = getModel().getBall();
        int ballX = ball.getPosition().getX()+ ball.getVelocity_x();
        int ballY = ball.getPosition().getY()+ ball.getVelocity_y();
        int leftBound = getModel().getPosition().getX();
        int rightBound = getModel().getPosition().getX()+getModel().getWidth()-2;
        int upperBound = getModel().getPosition().getY();
        int lowerBound = getModel().getPosition().getY()+getModel().getHeight();


        if (ballY >= lowerBound) {
            getModel().setLifes(getModel().getLifes() - 1);

            if (getModel().getLifes() == 0) {
                game.setState(new MenuLoserState(new MenuLoser()));
            }
            else {
                getModel().setBall(new Ball(leftBound+getModel().getWidth()/2,  upperBound+ getModel().getHeight()-12));
                gracetimeStart = System.currentTimeMillis();
                ballVisible = false;
            }
        }

        if (ballX <= leftBound) {
            ball.setPosition(leftBound, ball.getPosition().getY());
            ball.setVelocity_x(-ball.getVelocity_x());
        }
        if (ballX >= rightBound) {
            ball.setPosition(rightBound+1, ball.getPosition().getY());
            ball.setVelocity_x(-ball.getVelocity_x());
        }

        if (ballY <= upperBound-1) {
            ball.setPosition(ball.getPosition().getX(), upperBound);
            ball.setVelocity_y(-ball.getVelocity_y());
        }
    }

    @Override
    public boolean isVisible() {
        return ballVisible;
    }
}
