package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.viewer.blockViewer.BlockViewer;

public abstract class Block extends Element{
    protected int sizex = 11, sizey = 3;
    protected boolean destroyed;
    protected BlockViewer blockViewer;
    protected int lifes;

    public Block(int x, int y) {
        super(x, y);
        this.destroyed = false;
        this.lifes = 1;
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


    public int getLifes(){return lifes;};

    public void setLifes(int lifes) {
        this.lifes = lifes;
    }
}
