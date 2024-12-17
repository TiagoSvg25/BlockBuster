package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;

public class VerticalBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>();
    private String foregroundColor = "#FAFAFA";
    private String backgroundColor = "#2F2FF0";

    public VerticalBlock(int x, int y) {
        super(x,y);
        drawSkin();
    }

    @Override
    public void drawSkin() {
        skin.add("|‾‾‾‾‾‾‾‾‾|");
        skin.add("|    ↕    |");
        skin.add("|̲̲̲̲̲̲̲̲̲|");
    }

    @Override
    public String getBackgroundColor() {
        return backgroundColor;
    }

    @Override
    public String getForegroundColor() {
        return foregroundColor;
    }

    @Override
    public ArrayList<String> getSkin() {
        return skin;
    }
}
