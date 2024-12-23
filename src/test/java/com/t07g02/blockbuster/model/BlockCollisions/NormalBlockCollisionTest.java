package com.t07g02.blockbuster.model.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.NormalBlockCollision;
import com.t07g02.blockbuster.model.game.elements.NormalBlock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import com.t07g02.blockbuster.model.game.elements.Block;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class NormalBlockCollisionTest {
    private NormalBlockCollision normalBlockCollision;
    private Arena arena;
    private List<BlockCollision> blockCollisions;
    private List<Block> blocks;
    private Block block;
    @BeforeEach
    public void setup(){
        arena = new Arena(77, 45,10,5);
        block = new NormalBlock(10,10);
        blocks = Arrays.asList(block);
        arena.setBlocks(blocks);
        normalBlockCollision = new NormalBlockCollision(arena, block);
        blockCollisions = Arrays.asList(normalBlockCollision);
        arena.setBlockCollisions(blockCollisions);
    }

    @Test
    public void destroyTest(){
        Assertions.assertFalse(normalBlockCollision.isDestroyable());
        normalBlockCollision.destroy();
        Assertions.assertTrue(normalBlockCollision.isDestroyable());
        normalBlockCollision.destroy();
        Assertions.assertTrue(normalBlockCollision.isDestroyable());
    }

}


