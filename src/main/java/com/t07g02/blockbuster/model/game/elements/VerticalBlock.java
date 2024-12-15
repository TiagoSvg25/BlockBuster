package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.blockViewer.VerticalBlockViewer;

public class VerticalBlock extends Block{


    public VerticalBlock(int x, int y) {
        super(x,y);
        blockViewer = new VerticalBlockViewer();
    }
}
