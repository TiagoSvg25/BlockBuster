package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

import java.util.ArrayList;

public class NormalBlockCollision extends BlockCollision{


    public NormalBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        destroyable = true;
        model.getBlocks().remove(block);
    }
}
