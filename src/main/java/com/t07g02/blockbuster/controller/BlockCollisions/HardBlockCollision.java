package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class HardBlockCollision extends BlockCollision{
    public HardBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        if(block.getHits() == 1){
            model.getBlocks().remove(block);
            destroyable = true;
        }
        else{
            block.setHits(1);
        }
    }
}
