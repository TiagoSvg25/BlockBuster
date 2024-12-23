package com.t07g02.blockbuster.model.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.game.elements.BlockCollisions.HardBlockCollision;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import com.t07g02.blockbuster.model.game.elements.HardBlock;
import com.t07g02.blockbuster.model.game.elements.Block;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class HardBlockCollisionTest {
    private HardBlockCollision hardBlockCollision;
    private Arena arena;
    private List<BlockCollision> blockCollisions;
    private List<Block> blocks;
    private Block block;
    @BeforeEach
    public void setup(){
        arena = new Arena(77, 45,10,5);
        block = new HardBlock(10,10);
        blocks = Arrays.asList(block);
        arena.setBlocks(blocks);
        hardBlockCollision = new HardBlockCollision(arena, block);
        blockCollisions = Arrays.asList(hardBlockCollision);
        arena.setBlockCollisions(blockCollisions);
    }

    @Test
    public void destroyTest(){
        Assertions.assertFalse(hardBlockCollision.isDestroyable());
        hardBlockCollision.destroy();
        Assertions.assertFalse(hardBlockCollision.isDestroyable());
        hardBlockCollision.destroy();
        Assertions.assertTrue(hardBlockCollision.isDestroyable());
        hardBlockCollision.destroy();
        Assertions.assertTrue(hardBlockCollision.isDestroyable());
    }

}
