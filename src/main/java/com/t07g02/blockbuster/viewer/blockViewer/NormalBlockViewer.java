package com.t07g02.blockbuster.viewer.blockViewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Element;

import java.util.Random;

public class NormalBlockViewer extends BlockViewer{
    private TextColor color;
    public NormalBlockViewer(){
        String[] pastelColors = {"#FFB3BA","#FFDFBA","#FFFFBA","#BAFFC9","#BAE1FF","#D7BAFF","#FFC3A0","#C4E4D3","#E3DFFF","#FADADD"};

        // Select a random color from the array
        Random random = new Random();
        String randomColor = pastelColors[random.nextInt(pastelColors.length)];
        color = TextColor.Factory.fromString(randomColor);
    }
    @Override
    public void draw(Element block, Screen screen) {

        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(color);
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));

        graphics.putString(block.getPosition().getX(), block.getPosition().getY(),        "|‾‾‾‾‾‾‾‾‾|");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|         |");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|̲̲̲̲̲̲̲̲̲|");
    }
}
