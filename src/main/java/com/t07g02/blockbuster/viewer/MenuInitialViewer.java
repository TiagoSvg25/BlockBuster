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

    @Override
    protected void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        drawAscii(graphics, getModel().titlePosition.getX()+5, getModel().titlePosition.getY());
    }


    protected void drawAscii(TextGraphics graphics, int x, int y) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));


        String[] art = {
                    "  ____    _                  _      ____                  _                 ",
                    " | __ )  | |   ___     ___  | | __ | __ )   _   _   ___  | |_    ___   _ __ ",
                    " |  _ \\  | |  / _ \\   / __| | |/ / |  _ \\  | | | | / __| | __|  / _ \\ | '__|",
                    " | |_) | | | | (_) | | (__  |   <  | |_) | | |_| | \\__ \\ | |_  |  __/ | |   ",
                    " |____/  |_|  \\___/   \\___| |_|\\_\\ |____/   \\__,_| |___/  \\__|  \\___| |_|   ",
                    "                                                                           "
        };


        for (int i = 0; i < art.length; i++) {
            graphics.putString(x, y + i, art[i]);
        }
    }


    @Override
    protected void drawMenuEntries(TextGraphics graphics, Menu model) {
        int x, y;

        for (int i = 0; i < model.getNumberEntries(); i++) {
            x = model.entriesPosition.getX();
            y = model.entriesPosition.getY() + 4*i;

            switch (i) {
                case 0:
                    break;
                case 1:
                    x -= 3;
                    break;
                case 2:
                    break;
            }

            String color = model.isSelected(i) ? "#FFD700" : "#FFFFFF";
            String blockColor = "#FFD700";

            drawSingleEntry(graphics, x, y, model.getEntry(i), color);


            graphics.setForegroundColor(TextColor.Factory.fromString(blockColor));
            graphics.putString(40, y - 1, "╔══════════════╗");

            graphics.setForegroundColor(TextColor.Factory.fromString(blockColor));
            graphics.putString(40, y, "║");
            graphics.putString(55, y, "║");

            graphics.setForegroundColor(TextColor.Factory.fromString(color));

            graphics.setForegroundColor(TextColor.Factory.fromString(blockColor));
            graphics.putString(40, y + 1, "╚══════════════╝");
        }
    }
}
