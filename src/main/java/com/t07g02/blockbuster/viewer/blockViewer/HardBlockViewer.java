package com.t07g02.blockbuster.viewer.blockViewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.model.game.elements.HardBlock;

public class HardBlockViewer extends BlockViewer{
    @Override
    public void draw(Element block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#c5c5c5"));
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));

        Block hardblock = (Block) block;

        if(hardblock.getLifes() == 2) {
            graphics.putString(block.getPosition().getX(), block.getPosition().getY(), "|‾‾‾‾‾‾‾‾‾|");
            graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|‾‾‾‾|̲̲̲̲|");
            graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|̲̲̲̲̲̲̲̲̲|");
        }

        else {
            graphics.putString(block.getPosition().getX(), block.getPosition().getY(),     "|_/‾\\_/‾\\_|");
            graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 1, "|‾\\_/‾‾\\_/|");
            graphics.putString(block.getPosition().getX(), block.getPosition().getY() + 2, "|_/‾‾‾\\_/‾|");
        }
    }
}
