package com.t07g02.blockbuster.model.game.elements;
import com.t07g02.blockbuster.controller.BlockCollisions.NormalBlockCollision;
import com.t07g02.blockbuster.viewer.NormalBlockViewer;

public class NormalBlock extends Block{

    public NormalBlock(int x, int y) {
        super(x, y);
        blockViewer = new NormalBlockViewer();
    }
}
