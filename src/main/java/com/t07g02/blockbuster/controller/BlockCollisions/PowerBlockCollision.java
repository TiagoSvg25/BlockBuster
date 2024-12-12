package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class PowerBlockCollision extends BlockCollision{
    public PowerBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        model.getBall().setPowerBall(true);
        model.getBlocks().remove(block);
    }
}
