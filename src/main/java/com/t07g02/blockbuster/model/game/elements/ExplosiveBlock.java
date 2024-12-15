package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.blockViewer.ExplosiveBlockViewer;

public class ExplosiveBlock extends Block{
    public ExplosiveBlock(int x, int y) {
        super(x,y);
        blockViewer = new ExplosiveBlockViewer();
    }
}
