package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.LifeBlockViewer;
import com.t07g02.blockbuster.viewer.NormalBlockViewer;

public class LifeBlock extends Block{

    public LifeBlock(int x, int y) {
        super(x,y);
        blockViewer = new LifeBlockViewer();
    }

    @Override
    public boolean isdestroyed() {
        return true;
    }
}
