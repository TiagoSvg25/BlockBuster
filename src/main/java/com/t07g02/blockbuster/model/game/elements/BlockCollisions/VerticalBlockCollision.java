package com.t07g02.blockbuster.model.game.elements.BlockCollisions;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

import java.util.ArrayList;

public class VerticalBlockCollision extends BlockCollision{


    public VerticalBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        destroyable = true;
        Block block0 = block;
        ArrayList<BlockCollision> blocksToDestroy = new ArrayList<>();
        for(BlockCollision blockCollision : model.getBlockCollisions()){

            if(blockCollision.getBlock().getPosition()!=block0.getPosition()) {
                if (blockCollision.getBlock().getPosition().getX() == block0.getPosition().getX()) {
                    blocksToDestroy.add(blockCollision);
                }
            }
        }
        if(!blocksToDestroy.isEmpty()){
            for(BlockCollision blockCollision : blocksToDestroy){
                if(!(blockCollision instanceof VerticalBlockCollision)){
                    blockCollision.destroy();
                }
                else{
                    model.getBlockCollisions().remove(blockCollision);
                    model.getBlocks().remove(blockCollision.getBlock());
                }
            }
        }
    }
}
