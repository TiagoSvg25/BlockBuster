package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Element;

public class ExplosiveBlockViewer extends BlockViewer{
    @Override
    public void draw(Element block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#F02F2F"));
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));

        graphics.putString(block.getPosition().getX(), block.getPosition().getY(),        "|‾‾‾‾‾‾‾‾‾|");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|  T N T  |");
        graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|̲̲̲̲̲̲̲̲̲|");
    }
}
