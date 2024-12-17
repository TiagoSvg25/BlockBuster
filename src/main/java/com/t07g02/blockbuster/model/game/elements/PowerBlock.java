package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;
import java.util.Arrays;

public class PowerBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>(Arrays.asList(
            "|‾‾‾‾‾‾‾‾‾|",
            "|    ✶    |",
            "|̲̲̲̲̲̲̲̲̲|"
    ));
    private String foregroundColor = "#FEFEFE";
    private String backgroundColor = "#FFA500";
    public PowerBlock(int x, int y) {
        super(x,y);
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
