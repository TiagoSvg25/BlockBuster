package com.t07g02.blockbuster.model.game.elements.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class HardBlockCollision extends BlockCollision{
    public HardBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        if(block.getLifes() == 1){
            destroyable = true;
        }
        else{
            block.setLifes(block.getLifes()-1);
        }
    }
}
