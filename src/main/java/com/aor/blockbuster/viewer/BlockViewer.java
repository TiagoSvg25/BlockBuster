package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.Block;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import javax.lang.model.element.Element;

public class BlockViewer implements ElementViewer{
    @Override
    public void draw(Block block, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(textColor);
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));
        graphics.putString(x,y, "|         |");
        graphics.putString(x,y+1, "|         |");
        graphics.putString(x,y+2, "|_________|");
    }
}
