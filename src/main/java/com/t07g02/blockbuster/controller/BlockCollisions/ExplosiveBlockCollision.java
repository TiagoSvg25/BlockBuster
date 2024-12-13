package com.t07g02.blockbuster.controller.BlockCollisions;

import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;

import java.util.ArrayList;

public class ExplosiveBlockCollision extends BlockCollision{
    public ExplosiveBlockCollision(Arena model, Block block) {
        super(model, block);
    }

    @Override
    public void destroy() {
        destroyable = true;
        Block block0 = block;
        model.getBlocks().remove(block);
        ArrayList<BlockCollision> blocksToDestroy = new ArrayList<>();
        for(BlockCollision blockCollision : model.getBlockCollisions()){
            Position posBlock1 = blockCollision.getBlock().getPosition();
            Position posBlock = block0.getPosition();
            if(blockCollision.getBlock().getPosition()!=block0.getPosition()) {
                if (posBlock1.getY() == posBlock.getY() && (posBlock1.getX() == posBlock.getX() - block0.getSizeX() || posBlock1.getX() == posBlock.getX() + block0.getSizeX())) {
                    blocksToDestroy.add(blockCollision);
                }
                if (posBlock1.getX() == posBlock.getX() && (posBlock1.getY() == posBlock.getY() - block0.getSizeY() || posBlock1.getY() == posBlock.getY() + block0.getSizeY())) {
                    blocksToDestroy.add((blockCollision));
                }
            }
        }
        if(!blocksToDestroy.isEmpty()){
            for(BlockCollision blockCollision : blocksToDestroy){
                blockCollision.destroy();
                if(blockCollision.isDestroyable()){
                    model.getBlockCollisions().remove(blockCollision);
                }
            }
        }
    }
}
