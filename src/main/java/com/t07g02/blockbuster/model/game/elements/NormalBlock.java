package com.t07g02.blockbuster.model.game.elements;

import java.util.ArrayList;
import java.util.Random;

public class NormalBlock extends Block{
    private ArrayList<String> skin = new ArrayList<>();
    private String foregroundColor = "#000000";
    private String backgroundColor;

    public NormalBlock(int x, int y) {
        super(x, y);
        drawSkin();
        setBackgroundColor();
    }

    @Override
    public void drawSkin() {
        skin.add("|‾‾‾‾‾‾‾‾‾|");
        skin.add("|         |");
        skin.add("|̲̲̲̲̲̲̲̲̲|");
    }

    // Esta parte do codigo foi escrita por José Lobo up202306317, Ele merece todo o credito
    private void setBackgroundColor(){
        String[] pastelColors = {"#FFB3BA","#FFDFBA","#FFFFBA","#BAFFC9","#BAE1FF","#D7BAFF","#FFC3A0","#C4E4D3","#E3DFFF","#FADADD"};
        Random random = new Random();
        backgroundColor = pastelColors[random.nextInt(pastelColors.length)];
    }
    @Override
    public String getForegroundColor() {
        return foregroundColor;
    }

    @Override
    public String getBackgroundColor() {

        return backgroundColor;
    }

    //@Override
    //public ArrayList<String> getSkin() {
       // return skin;
    //}
}
