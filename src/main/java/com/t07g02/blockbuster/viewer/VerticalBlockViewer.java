package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Element;

public class VerticalBlockViewer extends BlockViewer{
    @Override
    public void draw(Element block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#2F2FF0"));
        graphics.setForegroundColor(TextColor.Factory.fromString("#FAFAFA"));

        graphics.putString(block.getPosition().getX(), block.getPosition().getY(),        "|‾‾‾‾‾‾‾‾‾|");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|    ↕    |");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|̲̲̲̲̲̲̲̲̲|");
    }
}
