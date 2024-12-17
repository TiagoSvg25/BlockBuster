package com.t07g02.blockbuster.model.game.elements;


import com.t07g02.blockbuster.viewer.blockViewer.BlockViewer;

import java.util.ArrayList;

public abstract class Block extends Element{
    protected int sizex = 11, sizey = 3;
    protected boolean destroyed;
    protected BlockViewer blockViewer;
    protected int lifes;
    protected ArrayList<String> skin = new ArrayList<>();
    protected String backgroundColor;
    protected String foregroundColor;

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

    public abstract void drawSkin();

    public ArrayList<String> getSkin() {
        return skin;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public String getForegroundColor() {
        return foregroundColor;
    }

    public int getLifes(){return lifes;};

    public void setLifes(int lifes) {
        this.lifes = lifes;
    }
}
