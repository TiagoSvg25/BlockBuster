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
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY(), "Instruções do Jogo:");

        String[] instructions = {
                "1. Utilize as setas do teclado para mover a plataforma.",
                "2. Destrua os blocos e evite que a bola caia.",
                "3. Aproveite os blocos especiais para ganhar vantagens e superar desafios!"
        };

        for (int i = 0; i < instructions.length; i++) {
            graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY() + 2 + i, instructions[i]);
        }
    }
}


