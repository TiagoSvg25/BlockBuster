package com.t07g02.blockbuster.model.game.elements.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

import java.util.ArrayList;
import java.util.List;

public abstract class BlockCollision {
    protected Arena model;
    protected List<Block> blocks;
    protected Block block;
    protected boolean destroyable;
    public BlockCollision(Arena model, Block block){
        this.block=block;
        this.blocks = model.getBlocks();
        this.model = model;
        destroyable = false;
    }

    public Block getBlock() {
        return block;
    }

    public boolean isDestroyable() {
        return destroyable;
    }

    public abstract void destroy();
}
