package com.t07g02.blockbuster.model.game.elements.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class PowerBlockCollision extends BlockCollision{
    public PowerBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        destroyable = true;
        model.getBall().setPowerBall(true);
        model.getBall().setPowerTimeStart(System.currentTimeMillis());
    }
}
