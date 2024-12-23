package com.t07g02.blockbuster.model.game.elements.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

public class LifeBlockCollision extends BlockCollision{

    public LifeBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        if(destroyable==false){
            model.setLifes(model.getLifes()+1);
        }
        destroyable = true;
    }
}
