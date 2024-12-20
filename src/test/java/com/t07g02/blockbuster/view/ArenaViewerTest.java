package com.t07g02.blockbuster.view;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.viewer.ArenaViewer;
import com.t07g02.blockbuster.viewer.BallViewer;
import com.t07g02.blockbuster.viewer.ElementViewer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.runners.MockitoJUnitRunner;
import org.w3c.dom.Text;

import java.io.IOException;

public class ArenaViewerTest {
    private Arena arena;
    private Screen screen;
    private ArenaViewer arenaViewer;
    private ArenaBuilder arenaBuilder;
    private TextGraphics graphics,graphicsSides;
    private Element element;
    private ElementViewer elementViewer;
    @BeforeEach
    public void setup() throws IOException {
        arena = new Arena(77,45,0,0);
        arenaBuilder = new ArenaBuilder(arena);
        screen = Mockito.mock(Screen.class);
        arenaBuilder.createArena();
        arenaViewer = new ArenaViewer(arena);
    }

    @Test
    public void drawUITest() throws IOException {
        graphics = Mockito.mock(TextGraphics.class);
        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
        arena.setLifes(2);
        arenaViewer.drawModel(arena,screen);
        int lives = arena.getLifes();
        for (int i = 0; i < lives; i++){
            Mockito.verify(graphics).putString(arena.getPosition().getX()+2*i, arena.getPosition().getY()-3,""+ Symbols.HEART);

        }
    }

    @Test
    public void drawArenaBordersTest(){
        graphics = Mockito.mock(TextGraphics.class);
        graphicsSides = Mockito.mock(TextGraphics.class);
        Mockito.when(screen.newTextGraphics()).thenReturn(graphics,graphicsSides);
        arenaViewer.drawModel(arena,screen);

        Mockito.verify(graphics,Mockito.atLeastOnce()).setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        Mockito.verify(graphicsSides,Mockito.atLeastOnce()).setBackgroundColor(TextColor.Factory.fromString("#FFFFFF"));

        int x = arena.getPosition().getX() - 1;
        int y = arena.getPosition().getY() - 1;
        int width = arena.getWidth() + 1;
        int height = arena.getHeight() + 1;

        for (int i = x; i < x + width;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(i, y, String.valueOf(Symbols.SOLID_SQUARE));
            Mockito.verify(graphics,Mockito.times(1)).putString(i, y + height - 1, String.valueOf(Symbols.SOLID_SQUARE));
        }

        for (int j = y; j < y + height; j++){
            Mockito.verify(graphicsSides,Mockito.times(1)).putString(x, j," ");
            Mockito.verify(graphicsSides,Mockito.times(1)).putString(x + width, j, " ");
        }

        Mockito.verify(graphics,Mockito.times(1)).putString(x, y, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        Mockito.verify(graphics,Mockito.times(1)).putString(x + width , y, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        Mockito.verify(graphics,Mockito.times(1)).putString(x, y + height - 1, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        Mockito.verify(graphics,Mockito.times(1)).putString(x + width , y + height - 1, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
    }

    @Test
    public void drawSingleElementTest(){
        graphics = Mockito.mock(TextGraphics.class);
        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
        arenaViewer.drawModel(arena,screen);
    }
}
