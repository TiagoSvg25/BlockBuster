package com.t07g02.blockbuster.model.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.*;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.PowerBlockCollision;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class PowerBlockCollisionTest {
    private BlockCollision blockCollision;
    private Arena arena;
    private List<BlockCollision> blockCollisions;
    private List<Block> blocks;
    private Block block;
    private Ball ball;
    @BeforeEach
    public void setup(){
        ball = new Ball(2,3);
        arena = new Arena(77, 45,10,5);
        arena.setBall(ball);
        block = new PowerBlock(11,9);
        blocks = Arrays.asList(block);
        arena.setBlocks(blocks);
        blockCollision = new PowerBlockCollision(arena, block);
        blockCollisions = Arrays.asList(blockCollision);
        arena.setBlockCollisions(blockCollisions);
    }

    @Test
    public void destroyTest(){
        Assertions.assertFalse(blockCollision.isDestroyable());
        Assertions.assertFalse(ball.isPowerBall());
        blockCollision.destroy();
        Assertions.assertTrue(blockCollision.isDestroyable());
        Assertions.assertTrue(ball.isPowerBall());
    }



}