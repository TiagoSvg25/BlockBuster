package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.viewer.BlockViewer;

public abstract class Block extends Element implements Destroyable{
    protected int sizex = 11, sizey = 3;
    protected boolean destroyed;
    protected BlockViewer blockViewer;

    public Block(int x, int y) {
        super(x, y);
        this.destroyed = false;
    }

    public int getSizeX() {
        return sizex;
    }

    public int getSizeY() {
        return sizey;
    }

    public BlockViewer getBlockViewer() {
        return blockViewer;
    }


}
