package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;
import java.util.Arrays;

public class ExplosiveBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>(Arrays.asList(
            "|‾‾‾‾‾‾‾‾‾|",
            "|  T N T  |",
            "|̲̲̲̲̲̲̲̲̲|"
    ));
    private String foregroundColor = "#FFFFFF";
    private String backgroundColor = "#F02F2F";
    public ExplosiveBlock(int x, int y) {
        super(x,y);

    }



    @Override
    public ArrayList<String> getSkin() {
        return skin;
    }

    @Override
    public String getForegroundColor() {
        return foregroundColor;
    }

    @Override
    public String getBackgroundColor() {
        return backgroundColor;
    }
}
