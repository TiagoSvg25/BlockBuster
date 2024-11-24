package com.t07g02.blockbuster.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Platform;
import com.t07g02.blockbuster.viewer.ArenaViewer;
import com.t07g02.blockbuster.viewer.BallViewer;
import com.t07g02.blockbuster.viewer.PlatformViewer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class ArenaViewerTest {
    private Arena arena;
    private Screen screen;
    private Ball ball;
    private Platform platform;
    private ArenaViewer arenaViewer;
    private TextGraphics graphics;

    @BeforeEach
    public void setup(){
        arena = new Arena(50,50);
        graphics = Mockito.mock(TextGraphics.class);
        screen = Mockito.mock(Screen.class);
        arena.setPlatform(new Platform(10,12,20));
        arena.setBall(new Ball(20,20));


        arenaViewer = new ArenaViewer(arena);
        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);


    }

    @Test
    public void refresh_clear() throws IOException {
        arenaViewer.draw(screen);
        Mockito.verify(screen,Mockito.times(1)).refresh();
        Mockito.verify(screen,Mockito.times(1)).clear();
    }


}
