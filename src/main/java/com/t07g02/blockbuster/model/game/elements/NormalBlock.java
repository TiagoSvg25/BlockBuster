package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.viewer.BlockViewer;
import com.t07g02.blockbuster.viewer.NormalBlockViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class NormalBlock extends Block{
    public NormalBlock(int x, int y) {
        super(x,y);
    }

    @Override
    public void setBlockViewer() {
        blockViewer = new NormalBlockViewer();
    }
}
