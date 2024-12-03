package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.menu.MenuInstructions;

public class MenuInstructionsViewer extends Viewer<MenuInstructions> {
    public MenuInstructionsViewer(MenuInstructions model) {
        super(model);
    }

    @Override
    public void drawModel(MenuInstructions model, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();

        drawTitle(graphics);
        drawMenuEntry(graphics, model);
    }

    private void drawTitle(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(5, 5, "Instruções do Jogo:");

        String[] instructions = {
                "1. Utilize as setas do teclado para mover a plataforma.",
                "2. Destrua os blocos e evite que a bola caia.",
                "3. Aproveite os blocos especiais para ganhar vantagens e superar desafios!"
        };

        for (int i = 0; i < instructions.length; i++) {
            graphics.putString(5, 8 + i, instructions[i]);
        }
    }

    private void drawMenuEntry(TextGraphics graphics, MenuInstructions model) {
        String color = model.isSelectedVoltar() ? "#FFD700" : "#FFFFFF";
        drawSingleEntry(graphics, 5, 12, "Voltar", color);
    }

    private void drawSingleEntry(TextGraphics graphics, int x, int y, String text, String color) {
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(x, y, text);
    }
}


