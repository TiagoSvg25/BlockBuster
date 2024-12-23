package com.t07g02.blockbuster.model;

import com.t07g02.blockbuster.model.game.elements.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Platform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

public class ArenaTest {
    private Arena arena;

    @BeforeEach
    public void setUp(){
        arena = new Arena(77, 45 , 10 ,5);
    }

    @Test
    public void getBlocksTest(){
        Assertions.assertNull(arena.getBlocks());
    }

    @Test
    public void getPlatformTest(){
        Assertions.assertNull(arena.getPlatform());
    }

    @Test
    public void getBallTest(){
        Assertions.assertNull(arena.getBall());
    }

    @Test
    public void getWidthTest(){
        Assertions.assertEquals(77, arena.getWidth());
    }

    @Test
    public void getHeightTest(){
        Assertions.assertEquals(45, arena.getHeight());
    }

    @Test
    public void setBlocksTest(){
        Block block1 = Mockito.mock(Block.class);
        Block block2 = Mockito.mock(Block.class);

        List<Block> blocks = new ArrayList<>();
        blocks.add(block1);
        blocks.add(block2);

        arena.setBlocks(blocks);
        Assertions.assertEquals(2, arena.getBlocks().size());
    }

    @Test
    public void setPlatformTest(){
        Platform platform = new Platform(33,40,20);
        arena.setPlatform(platform);
        Assertions.assertNotNull(arena.getPlatform());
        Assertions.assertEquals(platform, arena.getPlatform());
    }

    @Test
    public void setBallTest(){
        Ball ball = new Ball(15,25);
        arena.setBall(ball);
        Assertions.assertNotNull(arena.getBall());
        Assertions.assertEquals(ball, arena.getBall());
    }

    @Test
    public void getLifesTest(){
        Assertions.assertEquals(2, arena.getLifes());
    }

    @Test
    public void setLifesTest(){
        arena.setLifes(2);
        Assertions.assertEquals(2, arena.getLifes());
    }

    @Test
    public void getPositionTest(){
        Assertions.assertNotNull(arena.getPosition());
        Assertions.assertEquals(10, arena.getPosition().getX());
        Assertions.assertEquals(5, arena.getPosition().getY());
    }

    @Test
    public void getBlockCollisionsTest(){
        Assertions.assertNotNull(arena.getBlockCollisions());
        Assertions.assertTrue(arena.getBlockCollisions().isEmpty());
    }

    @Test
    public void setBlockCollisionsTest(){
        BlockCollision collision1 = Mockito.mock(BlockCollision.class);
        BlockCollision collision2 = Mockito.mock(BlockCollision.class);

        List<BlockCollision> collisions = new ArrayList<>();
        collisions.add(collision1);
        collisions.add(collision2);

        arena.setBlockCollisions(collisions);

        Assertions.assertEquals(2, arena.getBlockCollisions().size());

    }
}
