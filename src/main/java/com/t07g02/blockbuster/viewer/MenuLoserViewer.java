package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;

public class MenuLoserViewer extends MenuFinalViewer{
    public MenuLoserViewer(MenuFinal model) {
        super(model);
    }

    /*@Override
    protected void drawTitle(TextGraphics graphics){
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY(), "GAME OVER!");
    }*/

    @Override
    protected void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        drawAscii(graphics, getModel().titlePosition.getX()-5, getModel().titlePosition.getY());
    }


    protected void drawAscii(TextGraphics graphics, int x, int y) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));


        String[] art = {
                "   _____                                 ____                            _  ",
                "  / ____|                               / __ \\                          | | ",
                " | |  __    __ _   _ __ ___     ___    | |  | | __   __   ___   _ __    | | ",
                " | | |_ |  / _` | | '_ ` _ \\   / _ \\   | |  | | \\ \\ / /  / _ \\ | '__|   | | ",
                " | |__| | | (_| | | | | | | | |  __/   | |__| |  \\ V /  |  __/ | |      |_| ",
                "  \\_____|  \\__,_| |_| |_| |_|  \\___|    \\____/    \\_/    \\___| |_|      (_) ",
                "                                                                            ",
                "                                                                            "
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
            y = model.entriesPosition.getY() + 3*i;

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
            graphics.putString(30, y - 1, "╔══════════════╗");

            graphics.setForegroundColor(TextColor.Factory.fromString(blockColor));
            graphics.putString(30, y, "║");
            graphics.putString(45, y, "║");

            graphics.setForegroundColor(TextColor.Factory.fromString(color));

            graphics.setForegroundColor(TextColor.Factory.fromString(blockColor));
            graphics.putString(30, y + 1, "╚══════════════╝");
        }
    }
}
