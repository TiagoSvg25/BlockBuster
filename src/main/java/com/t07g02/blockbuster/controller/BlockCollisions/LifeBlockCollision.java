package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class LifeBlockCollision extends BlockCollision{

    public LifeBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        destroyable = true;
        model.setLifes(model.getLifes()+1);
        model.getBlocks().remove(block);
    }
}
