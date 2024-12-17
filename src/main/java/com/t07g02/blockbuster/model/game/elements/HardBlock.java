package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;

public class HardBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>();
    private String foregroundColor = "#c5c5c5";
    private String backgroundColor = "#808080";
    public HardBlock(int x, int y) {
        super(x,y);
        this.lifes = 2;
        drawSkin();
    }

    @Override
    public void drawSkin() {
        skin.add("|‾‾‾‾‾‾‾‾‾|");
        skin.add("|‾‾‾‾|̲̲̲̲|");
        skin.add("|̲̲̲̲̲̲̲̲̲|");
    }

    @Override
    public ArrayList<String> getSkin() {
        return skin;
    }

    @Override
    public String getBackgroundColor() {
        return backgroundColor;
    }

    @Override
    public String getForegroundColor() {
        return foregroundColor;
    }
}
