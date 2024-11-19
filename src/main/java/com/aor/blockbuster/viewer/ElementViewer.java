package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;

public abstract class ElementViewer {
    public abstract void draw(Element element, Screen screen);
}
