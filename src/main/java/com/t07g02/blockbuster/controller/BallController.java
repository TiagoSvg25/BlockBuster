package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.MenuLoserState;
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

    public BallController(Arena model) {
        super(model);
        timing = 0;
        gracetimeStart = System.currentTimeMillis(); // Start grace period immediately
        ballVisible = false; // Start with the ball invisible
        speed = 21;
        graceTime = 1000; // Grace period duration in milliseconds
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        Ball ball = getModel().getBall();

        // If within the grace period, handle blinking and keep the ball stationary
        if (gracetimeStart > 0 && (time - gracetimeStart < graceTime)) {
            ballVisible = (time - gracetimeStart) / 200 % 2 == 0; // Blink every 200ms
            return; // Exit early during grace period
        }

        // End the grace period if it's over
        if (gracetimeStart > 0 && (time - gracetimeStart >= graceTime)) {
            gracetimeStart = -1; // Reset grace period
            ballVisible = true; // Ensure the ball is visible after grace period
        }

        // Normal ball movement handling
        if (time - timing >= speed * ball.getVelocity_mod() -  2 * (ball.getVelocity_mod())-1) {
            boundsCollision(game);
            platformCollision();

            ball.setPosition(new Position(
                    ball.getPosition().getX() + ball.getVelocity_x(),
                    ball.getPosition().getY() + ball.getVelocity_y()));

            timing = time;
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

        if (ball.getPosition().getY() >= getModel().getHeight()) {
            getModel().setLifes(getModel().getLifes() - 1);

            if (getModel().getLifes() == 0) {
                game.setState(new MenuLoserState(new MenuLoser()));
            } else {
                // Create a new ball and start the grace period
                getModel().setBall(new Ball(getModel().getWidth() / 2, 13));
                gracetimeStart = System.currentTimeMillis(); // Start the grace period
                ballVisible = false; // Ensure the ball starts invisible
            }
        }

        if (ball.getPosition().getX() > 0) {
            ball.setVelocity_x(-ball.getVelocity_x());
        }
        if (ball.getPosition().getX() < getModel().getWidth()) {
            ball.setVelocity_x(-ball.getVelocity_x());
        }
        if (ball.getPosition().getY() > 0) {
            ball.setVelocity_y(-ball.getVelocity_y());
        }
        if (ball.getPosition().getY() < getModel().getHeight()) {
            ball.setVelocity_y(-ball.getVelocity_y());
        }
    }

    @Override
    public boolean isVisible() {
        return ballVisible;
    }
}
