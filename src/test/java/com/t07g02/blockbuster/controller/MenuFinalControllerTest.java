package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.controller.menu.MenuFinalController;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class MenuFinalControllerTest {
    private Game game;
    private KeyStroke keyStroke;
    private MenuFinal menuFinal;
    private MenuFinalController controller;
    private long time;

    @BeforeEach
    public void setUp(){
        game = Mockito.mock(Game.class);
        menuFinal = Mockito.mock(MenuFinal.class);
        keyStroke = Mockito.mock(KeyStroke.class);
        controller = new MenuFinalController(menuFinal);
    }

    @Test
    public void stepArrowUpTest() throws IOException {
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowUp);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuFinal).previousEntry();
    }

    @Test
    public void stepArrowDownTest() throws IOException{
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowDown);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuFinal).nextEntry();
    }

    @Test
    public void stepEnterRecomecarTest() throws IOException{
        Mockito.when(menuFinal.getCurrentEntry()).thenReturn(0);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(ArenaState.class));
    }

    @Test
    public void stepEnterMenuInicialTest() throws IOException{
        Mockito.when(menuFinal.getCurrentEntry()).thenReturn(1);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(MenuInitialState.class));
    }

    @Test
    public void stepEOFTest() throws IOException{
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.EOF);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(null);
    }

    @Test
    public void stepKeyNull() throws IOException{
        keyStroke = null;

        controller.step(game, keyStroke, time);

        Mockito.verify(menuFinal, Mockito.never()).previousEntry();
        Mockito.verify(menuFinal, Mockito.never()).nextEntry();
        Mockito.verify(game, Mockito.never()).setState(Mockito.any());
    }
}
