package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.blockViewer.PowerBlockViewer;

public class PowerBlock extends Block{
    public PowerBlock(int x, int y) {
        super(x,y);
        blockViewer = new PowerBlockViewer();
    }
}
