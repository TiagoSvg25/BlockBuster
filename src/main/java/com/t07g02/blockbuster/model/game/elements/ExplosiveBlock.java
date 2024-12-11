package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.ExplosiveBlockViewer;
import com.t07g02.blockbuster.viewer.PowerBlockViewer;

public class ExplosiveBlock extends Block{
    public ExplosiveBlock(int x, int y) {
        super(x,y);
        blockViewer = new ExplosiveBlockViewer();
    }

    @Override
    public boolean isdestroyed() {
        return true;
    }
}
