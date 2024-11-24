package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;

public abstract class ElementViewer {
    public abstract void draw(Element element, Screen screen);
}
