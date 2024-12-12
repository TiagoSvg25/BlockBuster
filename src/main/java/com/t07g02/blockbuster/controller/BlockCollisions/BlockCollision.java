package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

import java.util.ArrayList;
import java.util.List;

public abstract class BlockCollision {
    protected Arena model;
    protected List<Block> blocks;
    protected Block block;
    public BlockCollision(Arena model, Block block){
        this.block=block;
        this.blocks = model.getBlocks();
        this.model = model;
    }

    public Block getBlock() {
        return block;
    }

    public abstract void destroy();
}
