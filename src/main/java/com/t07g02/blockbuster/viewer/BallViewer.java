package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class BallViewer extends ElementViewer{
    @Override
    public void draw(Element ball, Screen screen) {
        Ball ballObject = (Ball) ball;
        TextGraphics graphics = screen.newTextGraphics();
        if(ballObject.isPowerBall()){
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
        }
        else{
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        }
        graphics.putString(ball.getPosition().getX(),ball.getPosition().getY(), String.valueOf(Symbols.FACE_BLACK));
    }
}