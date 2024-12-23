package com.t07g02.blockbuster.model.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.LifeBlockCollision;
import com.t07g02.blockbuster.model.game.elements.LifeBlock;
import com.t07g02.blockbuster.model.game.elements.NormalBlock;
import com.t07g02.blockbuster.model.game.elements.PowerBlock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import com.t07g02.blockbuster.model.game.elements.Block;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class LifeBlockCollisionTest {
    private BlockCollision blockCollision;
    private Arena arena;
    private List<BlockCollision> blockCollisions;
    private List<Block> blocks;
    private Block block;
    private int initiaLifes;
    @BeforeEach
    public void setup(){
        arena = new Arena(77, 45,10,5);
        block = new LifeBlock(11,9);
        blocks = Arrays.asList(block);
        initiaLifes = arena.getLifes();
        arena.setBlocks(blocks);
        blockCollision = new LifeBlockCollision(arena, block);
        blockCollisions = Arrays.asList(blockCollision);
        arena.setBlockCollisions(blockCollisions);
    }

    @Test
    public void destroyTest(){
        int expectedLifes = initiaLifes + 1;
        Assertions.assertFalse(blockCollision.isDestroyable());
        Assertions.assertEquals(arena.getLifes(), initiaLifes);
        blockCollision.destroy();
        Assertions.assertTrue(blockCollision.isDestroyable());
        Assertions.assertEquals(arena.getLifes(), expectedLifes);
        blockCollision.destroy();
        Assertions.assertTrue(blockCollision.isDestroyable());
        Assertions.assertEquals(arena.getLifes(), expectedLifes);
    }


}