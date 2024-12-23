package com.t07g02.blockbuster.viewer.blockViewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.googlecode.lanterna.screen.Screen;

public class BlockViewer {

    public void draw(Block block, Screen screen){
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString(block.getForegroundColor()));
        graphics.setBackgroundColor(TextColor.Factory.fromString(block.getBackgroundColor()));
        int i = 0;
        for (String s : block.getSkin()){
            graphics.putString(block.getPosition().getX(), block.getPosition().getY() + i,s);
            i++;
        }
    }
}
