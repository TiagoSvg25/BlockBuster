package com.t07g02.blockbuster.model.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.*;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExplosiveBlockCollisionTest {
    private BlockCollision blockCollision0, blockCollision1, blockCollision2, blockCollision3, blockCollision4;
    private Arena arena;
    private List<BlockCollision> blockCollisions;
    private List<Block> blocks;
    private Ball ball;
    private Block block0, block1, block2, block3, block4;
    private int initiaLifes;
    @BeforeEach
    public void setup(){
        ball = new Ball(2,3);
        arena = new Arena(77, 45,10,5);
        arena.setBall(ball);
        initiaLifes = arena.getLifes();
        block0 = new ExplosiveBlock(11,10);
        blockCollision0 = new ExplosiveBlockCollision(arena, block0);
    }

    @Test
    public void destroyWithNormalsTest(){

        block1 = new NormalBlock(0,10);
        block2 = new NormalBlock(22,10);
        block3 = new NormalBlock(11,13);
        block4 = new NormalBlock(11,7);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3, block4));
        arena.setBlocks(blocks);
        blockCollision1 = new NormalBlockCollision(arena, block1);
        blockCollision2 = new NormalBlockCollision(arena, block2);
        blockCollision3 = new NormalBlockCollision(arena, block3);
        blockCollision4 = new NormalBlockCollision(arena, block4);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4));
        arena.setBlockCollisions(blockCollisions);


        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());
        blockCollision0.destroy();
        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(blockCollision2.isDestroyable());
        Assertions.assertTrue(blockCollision3.isDestroyable());
        Assertions.assertTrue(blockCollision4.isDestroyable());
    }

    @Test
    public void destroyWithHardTest(){
        block1 = new HardBlock(0,10);
        block2 = new HardBlock(22,10);
        block3 = new HardBlock(11,13);
        block4 = new HardBlock(11,7);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3, block4));
        arena.setBlocks(blocks);
        blockCollision1 = new HardBlockCollision(arena, block1);
        blockCollision2 = new HardBlockCollision(arena, block2);
        blockCollision3 = new HardBlockCollision(arena, block3);
        blockCollision4 = new HardBlockCollision(arena, block4);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4));
        arena.setBlockCollisions(blockCollisions);

        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());

        blockCollision0.destroy();

        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());
    }

    @Test
    public void destroyWithSemiHardTest(){
        block1 = new HardBlock(0,10);
        block2 = new HardBlock(22,10);
        block3 = new HardBlock(11,13);
        block4 = new HardBlock(11,7);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3, block4));
        for(Block block : blocks){
            block.setLifes(1);
        }
        arena.setBlocks(blocks);
        blockCollision1 = new HardBlockCollision(arena, block1);
        blockCollision2 = new HardBlockCollision(arena, block2);
        blockCollision3 = new HardBlockCollision(arena, block3);
        blockCollision4 = new HardBlockCollision(arena, block4);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4));
        arena.setBlockCollisions(blockCollisions);

        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());

        blockCollision0.destroy();

        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(blockCollision2.isDestroyable());
        Assertions.assertTrue(blockCollision3.isDestroyable());
        Assertions.assertTrue(blockCollision4.isDestroyable());
    }

    @Test
    public void destroyWithExplosive(){
        block1 = new ExplosiveBlock(0,10);
        block2 = new ExplosiveBlock(22,10);
        block3 = new ExplosiveBlock(11,13);
        block4 = new ExplosiveBlock(11,7);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3, block4));
        arena.setBlocks(blocks);
        blockCollision1 = new ExplosiveBlockCollision(arena, block1);
        blockCollision2 = new ExplosiveBlockCollision(arena, block2);
        blockCollision3 = new ExplosiveBlockCollision(arena, block3);
        blockCollision4 = new ExplosiveBlockCollision(arena, block4);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4));
        arena.setBlockCollisions(blockCollisions);

        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());

        blockCollision0.destroy();

        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(blockCollision2.isDestroyable());
        Assertions.assertTrue(blockCollision3.isDestroyable());
        Assertions.assertTrue(blockCollision4.isDestroyable());
    }

    @Test
    public void destroyWithExplosiveChain(){
        block1 = new ExplosiveBlock(22,10);
        block2 = new ExplosiveBlock(33,10);
        block3 = new NormalBlock(44,10);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3));
        arena.setBlocks(blocks);
        blockCollision1 = new ExplosiveBlockCollision(arena, block1);
        blockCollision2 = new ExplosiveBlockCollision(arena, block2);
        blockCollision3 = new NormalBlockCollision(arena, block3);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3));
        arena.setBlockCollisions(blockCollisions);
        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        blockCollision0.destroy();
        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(blockCollision2.isDestroyable());
        Assertions.assertTrue(blockCollision3.isDestroyable());
    }

    @Test
    public void destroyWithVertical(){
        block0 = new ExplosiveBlock(11,6);
        block1 = new NormalBlock(0,0);
        block2 = new NormalBlock(0,3);
        block3 = new NormalBlock(0,9);
        block4 = new VerticalBlock(0,6);
        blocks = new ArrayList<>(Arrays.asList(block0, block1, block2, block3, block4));
        arena.setBlocks(blocks);
        blockCollision0 = new ExplosiveBlockCollision(arena, block0);
        blockCollision1 = new NormalBlockCollision(arena, block1);
        blockCollision2 = new NormalBlockCollision(arena, block2);
        blockCollision3 = new NormalBlockCollision(arena, block3);
        blockCollision4 = new VerticalBlockCollision(arena, block4);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1,blockCollision2,blockCollision3,blockCollision4));
        arena.setBlockCollisions(blockCollisions);

        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(blockCollision2.isDestroyable());
        Assertions.assertFalse(blockCollision3.isDestroyable());
        Assertions.assertFalse(blockCollision4.isDestroyable());
        blockCollision0.destroy();
        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(blockCollision2.isDestroyable());
        Assertions.assertTrue(blockCollision3.isDestroyable());
        Assertions.assertTrue(blockCollision4.isDestroyable());
    }

    @Test
    public void destroyWithPower(){
        block1 = new PowerBlock(0,10);
        blocks = new ArrayList<>(Arrays.asList(block0, block1));
        arena.setBlocks(blocks);
        blockCollision1 = new PowerBlockCollision(arena, block1);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1));
        arena.setBlockCollisions(blockCollisions);
        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertFalse(ball.isPowerBall());
        blockCollision0.destroy();
        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertTrue(ball.isPowerBall());
    }

    @Test
    public void destroyWithLife(){
        block1 = new LifeBlock(0,10);
        blocks = new ArrayList<>(Arrays.asList(block0, block1));
        arena.setBlocks(blocks);
        blockCollision1 = new LifeBlockCollision(arena, block1);
        blockCollisions = new ArrayList<>(Arrays.asList(blockCollision0,blockCollision1));
        arena.setBlockCollisions(blockCollisions);
        Assertions.assertFalse(blockCollision0.isDestroyable());
        Assertions.assertFalse(blockCollision1.isDestroyable());
        Assertions.assertEquals(arena.getLifes(), initiaLifes);
        blockCollision0.destroy();
        Assertions.assertTrue(blockCollision0.isDestroyable());
        Assertions.assertTrue(blockCollision1.isDestroyable());
        Assertions.assertEquals(arena.getLifes(), initiaLifes+1);
    }
}
