package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.game.elements.Element;
import com.aor.blockbuster.model.game.elements.Platform;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class PlatformViewer extends ElementViewer{
    //public String getRectangleString(){
    //    return " ".repeat();
    //}
    @Override
    public void draw(Element platform, Screen screen) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(platform.getPosition().getX(),platform.getPosition().getY(), " ".repeat(20)); // tá errado
    }
}
