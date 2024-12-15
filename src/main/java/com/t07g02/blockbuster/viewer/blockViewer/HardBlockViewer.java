package com.t07g02.blockbuster.viewer.blockViewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Element;

public class HardBlockViewer extends BlockViewer{
    @Override
    public void draw(Element block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#c5c5c5"));
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));

        graphics.putString(block.getPosition().getX(), block.getPosition().getY(),        "|‾‾‾‾‾‾‾‾‾|");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|‾‾‾‾|̲̲̲̲|");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|̲̲̲̲̲̲̲̲̲|");
    }
}
