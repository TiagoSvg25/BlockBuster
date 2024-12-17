package com.t07g02.blockbuster.model.game.elements;

import com.googlecode.lanterna.Symbols;

import java.util.ArrayList;

public class LifeBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>();
    private String foregroundColor = "#F02F2F";
    private String backgroundColor = "#FFFFFF";

    public LifeBlock(int x, int y) {
        super(x,y);
        drawSkin();
    }

    @Override
    public void drawSkin() {
        skin.add("|‾‾‾‾‾‾‾‾‾|");
        skin.add("|    " + Symbols.HEART + "    |");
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
