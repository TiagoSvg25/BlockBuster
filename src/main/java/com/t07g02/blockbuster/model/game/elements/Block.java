package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.controller.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.viewer.BlockViewer;

public abstract class Block extends Element{
    protected int sizex = 11, sizey = 3;
    protected boolean destroyed;
    protected BlockViewer blockViewer;
    protected int hits;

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


    public int getHits(){return hits;};

    public void setHits(int hits) {
        this.hits = hits;
    }
}
