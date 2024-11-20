package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class BallViewer extends ElementViewer{
    @Override
    public void draw(Element ball, Screen screen) {
        System.out.println("tentou desenhar a bola");
        TextGraphics graphics = screen.newTextGraphics();
        graphics.putString(ball.getPosition().getX(),ball.getPosition().getY(), "o");
    }
}
