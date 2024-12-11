package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.PowerBlockViewer;

public class PowerBlock extends Block{
    public PowerBlock(int x, int y) {
        super(x,y);
        blockViewer = new PowerBlockViewer();
    }

    @Override

    public String destroy() {
        destroyed = true;
        return "power";
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }
}
