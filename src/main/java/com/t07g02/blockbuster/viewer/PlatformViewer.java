package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.elements.Platform;

public class PlatformViewer extends ElementViewer{
    @Override
    public void draw(Element element, Screen screen) {
        Platform platform = (Platform) element;
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(platform.getPosition().getX(),platform.getPosition().getY(), " ".repeat(platform.getSpace_size()));
    }
}
