package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.viewer.BlockViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public abstract class Block extends Element {
    private boolean destroyed;
    protected BlockViewer blockViewer;

    public abstract void setBlockViewer();

    public Block(int x, int y) {
        super(x, y);
        this.destroyed = false;
    }

    public BlockViewer getBlockViewer() {
        return blockViewer;
    }

    public void hit() {
        this.destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }
}
