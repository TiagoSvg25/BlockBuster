package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public abstract class BlockViewer extends ElementViewer {
    public abstract void draw(Element block, Screen screen);
}
