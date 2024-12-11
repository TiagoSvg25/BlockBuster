package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.viewer.BlockViewer;

public abstract class Block extends Element {
    private boolean destroyed;
    protected BlockViewer blockViewer;

    public Block(int x, int y) {
        super(x, y);
        this.destroyed = false;
    }

    public BlockViewer getBlockViewer() {
        return blockViewer;
    }


    public abstract boolean isdestroyed();
}
