package com.t07g02.blockbuster.viewer.menuViewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.viewer.Viewer;

public abstract class MenuViewer extends Viewer<Menu> {
    protected MenuViewer(Menu model) {
        super(model);
    }

    public void drawModel(Menu model, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();

        drawTitle(graphics);
        drawMenuEntries(graphics, model);
    }

    protected abstract void drawTitle(TextGraphics graphics);

    protected void drawMenuEntries(TextGraphics graphics, Menu model) {
        for (int i = 0; i < model.getNumberEntries(); i++) {
            String color = model.isSelected(i) ? "#FFD700" : "#FFFFFF";
            drawSingleEntry(graphics, model.entriesPosition.getX(), model.entriesPosition.getY() + i, model.getEntry(i), color);
        }
    }

    protected void drawSingleEntry(TextGraphics graphics, int x, int y, String text, String color) {
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(x, y, text);
    }

}
