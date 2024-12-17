package com.t07g02.blockbuster.viewer.menuViewer;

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
        drawAscii(graphics, getModel().titlePosition.getX()+10, getModel().titlePosition.getY());
    }


    protected void drawAscii(TextGraphics graphics, int x, int y) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00BFFF"));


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
        int x, y;

        for (int i = 0; i < model.getNumberEntries(); i++) {
            x = model.entriesPosition.getX();
            y = model.entriesPosition.getY() + 4*i;

            switch (i) {
                case 0:
                    x += 2;
                    break;
                case 1:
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
