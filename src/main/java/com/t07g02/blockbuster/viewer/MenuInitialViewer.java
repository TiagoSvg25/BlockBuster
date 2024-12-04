package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInitial;


public class MenuInitialViewer extends MenuViewer {
    public MenuInitialViewer(MenuInitial model) {
        super(model);
    }

    protected void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY(), "BlockBuster");
    }

}
