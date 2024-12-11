package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.HorizontalBlockViewer;

public class HorizontalBlock extends Block{
    public HorizontalBlock(int x, int y) {
        super(x,y);
        blockViewer = new HorizontalBlockViewer();
    }

    @Override
    public boolean isdestroyed() {
        return true;
    }
}
