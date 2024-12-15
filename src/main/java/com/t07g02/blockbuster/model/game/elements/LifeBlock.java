package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.blockViewer.LifeBlockViewer;

public class LifeBlock extends Block{


    public LifeBlock(int x, int y) {
        super(x,y);
        blockViewer = new LifeBlockViewer();
    }
}
