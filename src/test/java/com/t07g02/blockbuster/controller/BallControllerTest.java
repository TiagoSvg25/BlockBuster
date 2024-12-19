package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Platform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class BallControllerTest {
    private BallController ballController;
    private Arena arena;
    private Game game;
    private long time;
    private Ball ball;
    private Platform platform;
    @BeforeEach
    public void setup(){
        arena = new Arena(77,45,10,5);

        game = Mockito.mock(Game.class);
        time = 0;
        ballController = new BallController(arena);
        ball = new Ball(20,10);
        platform = new Platform(14,20,15);
        arena.setBall(ball);
        arena.setPlatform(platform);
    }

    @Test
    public void ballFollowsPlatformTest() {
        ball.setPosition(5, 44);
        ball.setVelocity_y(1);
        time += 21;
        ballController.step(game, null, time);
        ball.setPosition(10, 10);
        ball.setVelocity_y(0);
        ball.setVelocity_x(0);
        Position actual = ball.getPosition();
        ballController.step(game, null, time);
        Position expected = new Position(platform.getPosition().getX() + platform.getSpace_size() / 2, ball.getPosition().getY());
        Assertions.assertEquals(expected.getX(),actual.getX());
    }
}
