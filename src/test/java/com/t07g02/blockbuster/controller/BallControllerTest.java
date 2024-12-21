package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;

import com.t07g02.blockbuster.States.menuState.MenuLoserState;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Platform;
import com.t07g02.blockbuster.model.menu.MenuLoser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class BallControllerTest {
    private Arena arena;
    private BallController ballController;
    private Game game;
    private Ball ball;
    private Platform platform;
    private int time;
    @BeforeEach
    public void setup() {
        time = 21;
        ball = new Ball(0,0);
        platform = new Platform(10,10,20);
        arena = new Arena(40,20,0,0);
        arena.setBall(ball);
        arena.setPlatform(platform);
        ballController = new BallController(arena);
        game = Mockito.mock(Game.class);
    }
    @Test
    public void platformCollisionLeftMissTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(9,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(1, ball.getVelocity_y());
        Assertions.assertEquals(0, ball.getVelocity_x());
    }
    @Test
    public void platformCollisionLeftCornerTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(10,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(-1, ball.getVelocity_y());
        Assertions.assertEquals(-4, ball.getVelocity_x());
    }
    @Test
    public void platformCollisionLeftMiddleTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(16,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(-1, ball.getVelocity_y());
        Assertions.assertEquals(-1, ball.getVelocity_x());
    }
    @Test
    public void platformCollisionRightMiddleTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(25,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(-1, ball.getVelocity_y());
        Assertions.assertEquals(1, ball.getVelocity_x());
    }
    @Test
    public void platformCollisionRightCornerTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(30,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(-1, ball.getVelocity_y());
        Assertions.assertEquals(4, ball.getVelocity_x());
    }
    @Test
    public void platformCollisionRightMissTest(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(31,9);
        ballController.step(game,null,time);
        Assertions.assertEquals(1, ball.getVelocity_y());
        Assertions.assertEquals(0, ball.getVelocity_x());
    }


    @Test
    public void boundsCollisionLeft(){
        ball.setVelocity_x(-1);
        ball.setVelocity_y( 1);
        ball.setPosition(0,1);
        ballController.step(game,null,time);
        Assertions.assertEquals(0,ball.getPosition().getX());
        Assertions.assertEquals(3,ball.getPosition().getY());
    }
    @Test
    public void boundsCollisionRight(){
        ball.setVelocity_x(1);
        ball.setVelocity_y( 1);
        ball.setPosition(39,1);
        ballController.step(game,null,time);
        Assertions.assertEquals(39,ball.getPosition().getX());
        Assertions.assertEquals(3,ball.getPosition().getY());
    }
    @Test
    public void boundsCollisionTop(){
        ball.setVelocity_x( 1);
        ball.setVelocity_y(-1);
        ball.setPosition(20,0);
        ballController.step(game,null,time);
        Assertions.assertEquals(21,ball.getPosition().getX());
        Assertions.assertEquals(0,ball.getPosition().getY());
    }
    @Test
    public void boundsCollisionBottomGrace(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(20,arena.getHeight()+arena.getPosition().getY()-2);  //-2 porque é dado um step na função correctPosition() e outro (imaginário) na função boundsCollision()
        int expectedLifes = arena.getLifes()-1;
        ballController.step(game,null,time); time+=30;

        Assertions.assertEquals(expectedLifes, arena.getLifes());
        ball = arena.getBall();
        ballController.step(game, null, time); time+=30;
        Assertions.assertEquals(ball.getPosition(),new Position(20, 8));
        platform.setPosition(20,10);
        ballController.step(game, null, time); time+=(ballController.getGraceTime()-(30+30));
        Assertions.assertEquals(ball.getPosition(),new Position(30,8));

        ballController.step(game,null,time);
        Assertions.assertEquals(9, ball.getPosition().getY());
    }
    @Test
    public void boundsCollisionBottomLoser(){
        arena.setLifes(1);
        Game game = Mockito.mock(Game.class);
        MenuLoserState menuLoserState = new MenuLoserState(new MenuLoser());
        Mockito.when(game.getState()).thenReturn(menuLoserState);
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        ball.setPosition(20,arena.getHeight()+arena.getPosition().getY()-2);
        ballController.step(game, null, time);
        time += 30;
        Assertions.assertEquals(0, arena.getLifes());
        Assertions.assertEquals(game.getState().getClass(), MenuLoserState.class);
    }
}
