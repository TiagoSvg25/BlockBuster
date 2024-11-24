package com.t07g02.blockbuster.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.elements.Platform;
import com.t07g02.blockbuster.viewer.PlatformViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.Mockito;

public class PlataformViewTest {
    private Platform platform;
    private TextGraphics graphics;
    private Screen screen;

    @BeforeEach
    void setup(){
        platform = Mockito.mock(Platform.class);
        screen = Mockito.mock(Screen.class);
        graphics = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
        Mockito.when(platform.getPosition()).thenReturn(new Position(10,10));

    }

    @Test
    public void platformDraw(){
        PlatformViewer platformViewer = new PlatformViewer();
        platformViewer.draw(platform,screen);

        Mockito.verify(graphics,Mockito.times(1)).putString(10,10," ".repeat(20));
    }
}
