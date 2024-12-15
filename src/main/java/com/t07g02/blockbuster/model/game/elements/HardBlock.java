package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.blockViewer.HardBlockViewer;

public class HardBlock extends Block{

    public HardBlock(int x, int y) {
        super(x,y);
        this.lifes = 2;
        blockViewer = new HardBlockViewer();
    }
}
