package com.t07g02.blockbuster.model.game.elements;

import com.googlecode.lanterna.Symbols;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class LifeBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>(Arrays.asList(
            "|‾‾‾‾‾‾‾‾‾|",
            "|    " + Symbols.HEART + "    |",
            "|̲̲̲̲̲̲̲̲̲|"
    ));
    private String foregroundColor = "#F02F2F";
    private String backgroundColor = "#FFFFFF";

    public LifeBlock(int x, int y) {
        super(x,y);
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
