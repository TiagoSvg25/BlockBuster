package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;

public class MenuWinnerViewer extends MenuFinalViewer{
    public MenuWinnerViewer(MenuFinal model) {
        super(model);
    }

    @Override
    protected void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        drawAscii(graphics, getModel().titlePosition.getX()-1, getModel().titlePosition.getY());
    }


    protected void drawAscii(TextGraphics graphics, int x, int y) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));


        String[] art = {
                "   _____                   _                     _              _  ",
                "  / ____|                 | |                   | |            | | ",
                " | |  __    __ _   _ __   | |__     __ _   ___  | |_    ___    | | ",
                " | | |_ |  / _` | | '_ \\  | '_ \\   / _` | / __| | __|  / _ \\   | | ",
                " | |__| | | (_| | | | | | | | | | | (_| | \\__ \\ | |_  |  __/   |_| ",
                "  \\_____|  \\__,_| |_| |_| |_| |_|  \\__,_| |___/  \\__|  \\___|   (_) ",
                "                                                                   ",
                "                                                                   "
        };


        for (int i = 0; i < art.length; i++) {
            graphics.putString(x, y + i, art[i]);
        }
    }


    @Override
    protected void drawMenuEntries(TextGraphics graphics, Menu model) {
        int x;

        for (int i = 0; i < model.getNumberEntries(); i++) {
            x = model.entriesPosition.getX();

            switch (i) {
                case 0:
                    break;
                case 1:
                    x -= 1;
                    break;
            }

            String color = model.isSelected(i) ? "#FFD700" : "#FFFFFF";
            drawSingleEntry(graphics, x, model.entriesPosition.getY() + 2*i, model.getEntry(i), color);
        }
    }
}
