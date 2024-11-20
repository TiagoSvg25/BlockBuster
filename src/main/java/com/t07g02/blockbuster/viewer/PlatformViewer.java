package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class PlatformViewer extends ElementViewer{
    //public String getRectangleString(){
    //    return " ".repeat();
    //}
    @Override
    public void draw(Element platform, Screen screen) {
        System.out.println("tentou desenhar a plataforma");
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(platform.getPosition().getX(),platform.getPosition().getY(), " ".repeat(20)); // tá errado
    }
}
