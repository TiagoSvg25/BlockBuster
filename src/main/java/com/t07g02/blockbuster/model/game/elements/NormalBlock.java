package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.viewer.NormalBlockViewer;

public class NormalBlock extends Block{
    private boolean isdestroyed;
    public NormalBlock(int x, int y) {
        super(x,y);
        blockViewer = new NormalBlockViewer();
    }

    @Override
    public boolean isdestroyed(){
        return true;
    }

}
