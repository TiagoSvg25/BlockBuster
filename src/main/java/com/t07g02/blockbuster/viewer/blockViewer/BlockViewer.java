package com.t07g02.blockbuster.viewer.blockViewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.viewer.ElementViewer;

public abstract class BlockViewer extends ElementViewer {
    public abstract void draw(Element block, Screen screen);
}
