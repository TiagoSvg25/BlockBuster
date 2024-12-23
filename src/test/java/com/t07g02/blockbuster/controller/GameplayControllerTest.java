package com.t07g02.blockbuster.controller;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.*;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;

public class GameplayControllerTest {
    private Block block0,block1,block2,block3,block4,block5;
    private BlockCollision blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4,blockCollision5;
    private Arena arena;
    private GameplayController gameplayController;
    private Game game;
    private Ball ball;
    private int time;
    @BeforeEach
    public void setup(){
        time = 0;
        ball = new Ball(0,0);
        arena = new Arena(77,45,10,5);
        block0 = new NormalBlock(0, 0);     blockCollision0 = new NormalBlockCollision(arena, block0);
        block1 = new HardBlock(11, 0);      blockCollision1 = new HardBlockCollision(arena, block1);
        block2 = new LifeBlock(0, 3);       blockCollision2 = new LifeBlockCollision(arena, block2);
        block3 = new VerticalBlock(11, 3);  blockCollision3 = new VerticalBlockCollision(arena, block3);
        block4 = new ExplosiveBlock(22, 0); blockCollision4 = new ExplosiveBlockCollision(arena, block4);
        block5 = new PowerBlock(22, 3);     blockCollision5 = new PowerBlockCollision(arena, block5);
        ArrayList<Block> blocks = new ArrayList<>(Arrays.asList(block0,block1,block2,block3,block4,block5));
        ArrayList<BlockCollision> blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4,blockCollision5));
        arena.setBall(ball);
        arena.setBlocks(blocks);
        arena.setBlockCollisions(blockCollisions);
        gameplayController = new GameplayController(arena);
        game = Mockito.mock(Game.class);
    }

    @Test
    public void destroyOneBlockAtATimeTest(){
        ball.setPosition(30, 30);
        gameplayController.step(game, null, time); time+=21;//nada acontece

        ball.setPosition(0, 0);
        gameplayController.step(game, null, time); time+=21;//coloca o primeiro bloco na lista para destruir
        Assertions.assertTrue(arena.getBlocks().contains(block0));
        Assertions.assertTrue(arena.getBlockCollisions().contains(blockCollision0));
        gameplayController.step(game, null, time); time+=21;//destroi o primeiro bloco
        Assertions.assertFalse(arena.getBlockCollisions().contains(blockCollision0));
        Assertions.assertFalse(arena.getBlocks().contains(block0));
        ball.setPosition(12, 1);
        gameplayController.step(game, null, time); time+=21;//coloca o segundo bloco na lista para destruir
        gameplayController.step(game, null, time); time+=21;//destroi o segundo bloco

        ball.setPosition(5, 3);
        gameplayController.step(game, null, time); time+=21;//coloca o terceiro bloco na lista para destruir
        gameplayController.step(game, null, time); time+=21;//destroi o terceiro bloco

        ball.setPosition(32, 2);
        gameplayController.step(game, null, time); time+=21;//coloca o quarto bloco na lista para destruir
        gameplayController.step(game, null, time); time+=21;//destroi o quarto bloco

        ball.setPosition(21, 3);
        gameplayController.step(game, null, time); time+=21;//coloca o quinto bloco na lista para destruir
        gameplayController.step(game, null, time); time+=21;//destroi o quinto bloco

        ball.setPosition(23, 4);
        gameplayController.step(game, null, time); time+=21;//coloca o sexto bloco na lista para destruir
        gameplayController.step(game, null, time); time+=21;//destroi o sexto bloco

        Assertions.assertTrue(arena.getBlocks().isEmpty());
        Assertions.assertTrue(arena.getBlockCollisions().isEmpty());
    }

    @Test
    public void deflectBallVerticallyTest(){
        ball.setVelocity_x(1);
        ball.setVelocity_y(1);
        gameplayController.deflectBall(0);
        Assertions.assertEquals(1,  ball.getVelocity_x());
        Assertions.assertEquals(-1, ball.getVelocity_y());
    }
    @Test
    public void deflectBallHorizontallyTest(){
        ball.setVelocity_x(1);
        ball.setVelocity_y(1);
        gameplayController.deflectBall(1);
        Assertions.assertEquals(1,  ball.getVelocity_y());
        Assertions.assertEquals(-1, ball.getVelocity_x());
    }
    @Test
    public void dontDeflectBallTest(){
        ball.setVelocity_x(1);
        ball.setVelocity_y(1);
        gameplayController.deflectBall(-1);
        Assertions.assertEquals(1, ball.getVelocity_x());
        Assertions.assertEquals(1, ball.getVelocity_y());
    }

    @Test
    public void checkCollisionUpToDown(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(1);
        Position ballCollisionPosition = new Position(15,3);
        Position blockPosition = new Position(10,3);
        int inversion  = gameplayController.checkCollision(ballCollisionPosition, blockPosition);
        Assertions.assertEquals(inversion,0);
    }
    @Test
    public void checkCollisionDownToUp(){
        ball.setVelocity_x(0);
        ball.setVelocity_y(-1);
        Position ballCollisionPosition = new Position(15,5);
        Position blockPosition = new Position(10,3);
        int inversion  = gameplayController.checkCollision(ballCollisionPosition, blockPosition);
        Assertions.assertEquals(inversion,0);
    }
    @Test
    public void checkCollisionLeftToRight(){
        ball.setVelocity_x(1);
        ball.setVelocity_y(0);
        Position ballCollisionPosition = new Position(10,4);
        Position blockPosition = new Position(10,3);
        int inversion  = gameplayController.checkCollision(ballCollisionPosition, blockPosition);
        Assertions.assertEquals(inversion,1);
    }
    @Test
    public void checkCollisionRightToLeft(){
        ball.setVelocity_x(-1);
        ball.setVelocity_y( 0);
        Position ballCollisionPosition = new Position(20,4);
        Position blockPosition = new Position(10,3);
        int inversion  = gameplayController.checkCollision(ballCollisionPosition, blockPosition);
        Assertions.assertEquals(inversion,1);
    }
}
