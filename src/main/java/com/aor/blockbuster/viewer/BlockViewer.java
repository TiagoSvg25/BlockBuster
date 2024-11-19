package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.game.elements.Block;
import com.aor.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class BlockViewer extends ElementViewer {
    public void draw(Element block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        //graphics.setBackgroundColor(textColor);
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));
        graphics.putString(block.getPosition().getX(),block.getPosition().getY(), "|         |");
        graphics.putString(block.getPosition().getX(),block.getPosition().getY()+1, "|         |");
        graphics.putString(block.getPosition().getX(),block.getPosition().getY()+2, "|_________|");
    }


}
