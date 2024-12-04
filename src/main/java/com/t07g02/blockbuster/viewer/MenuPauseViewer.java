package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.menu.MenuPause;

public class MenuPauseViewer extends Viewer<MenuPause> {
    public MenuPauseViewer(MenuPause model) {
        super(model);
    }

    @Override
    public void drawModel(MenuPause model, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();

        drawTitle(graphics);
        drawMenuEntries(graphics, model);

    }

    private void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(5, 5, "Pausa");
    }

    private void drawMenuEntries(TextGraphics graphics, MenuPause model) {
        for (int i = 0; i < model.getNumberEntries(); i++) {
            String color = model.isSelected(i) ? "#FFD700" : "#FFFFFF";
            drawSingleEntry(graphics, 5, 7 + i, model.getEntry(i), color);
        }
    }

    private void drawSingleEntry(TextGraphics graphics, int x, int y, String text, String color) {
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(x, y, text);
    }
}

