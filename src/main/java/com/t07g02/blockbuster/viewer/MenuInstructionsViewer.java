package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInstructions;

public class MenuInstructionsViewer extends MenuViewer {
    public MenuInstructionsViewer(MenuInstructions model) {
        super(model);
    }

    protected void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.putString(getModel().titlePosition.getX()+18, getModel().titlePosition.getY(), "Instruções do Jogo:");

        String[] instructions = {
                "",
                "1. Utilize as setas do teclado para mover a plataforma.",
                "",
                "2. Destrua os blocos e evite que a bola caia.",
                "",
                "3. Aproveite os blocos especiais para ganhar vantagens."
        };

        for (int i = 0; i < instructions.length; i++) {
            graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY() + 2 + i, instructions[i]);
        }
    }

    @Override
    protected void drawMenuEntries(TextGraphics graphics, Menu model) {
        int x, y;

        for (int i = 0; i < model.getNumberEntries(); i++) {
            x = model.entriesPosition.getX();
            y = model.entriesPosition.getY() + 4*i;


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


