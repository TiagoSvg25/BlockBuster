package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;
import java.util.Arrays;

public class HardBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>(Arrays.asList(
            "|‾‾‾‾‾‾‾‾‾|",
            "|‾‾‾‾|̲̲̲̲|",
            "|̲̲̲̲̲̲̲̲̲|"));
    private ArrayList<String> destroyedSkin = new ArrayList<>(Arrays.asList(
            "|_/‾\\_/‾\\_|",
            "|‾\\_/‾‾\\_/|",
            "|_/‾‾‾\\_/‾|"));
    private String foregroundColor = "#c5c5c5";
    private String backgroundColor = "#808080";
    public HardBlock(int x, int y) {
        super(x,y);
        this.lifes = 2;

    }




    @Override
    public ArrayList<String> getSkin() {
        if(lifes > 1){
            return skin;
        }
        else{
            return destroyedSkin;
        }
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
