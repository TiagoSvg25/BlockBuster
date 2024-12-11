package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.VerticalBlockViewer;

public class VerticalBlock extends Block{


    public VerticalBlock(int x, int y) {
        super(x,y);
        blockViewer = new VerticalBlockViewer();
    }

    @Override
    public String destroy() {
        destroyed = true;
        return "vertical";
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

}
