package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class BallViewer extends ElementViewer{
    @Override
    public void draw(Element ball, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.putString(ball.getPosition().getX(),ball.getPosition().getY(), "o");
    }
}
