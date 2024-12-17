package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;

public class PowerBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>();
    private String foregroundColor = "#FEFEFE";
    private String backgroundColor = "#FFA500";
    public PowerBlock(int x, int y) {
        super(x,y);
        drawSkin();
    }

    @Override
    public void drawSkin() {
        skin.add("|‾‾‾‾‾‾‾‾‾|");
        skin.add("|    ✶    |");
        skin.add("|̲̲̲̲̲̲̲̲̲|");
    }

    @Override
    public String getForegroundColor() {
        return foregroundColor;
    }

    @Override
    public String getBackgroundColor() {
        return backgroundColor;
    }

    @Override
    public ArrayList<String> getSkin() {
        return skin;
    }
}
