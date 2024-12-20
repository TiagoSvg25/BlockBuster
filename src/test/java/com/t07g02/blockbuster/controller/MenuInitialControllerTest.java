package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.menuState.MenuInstructionsState;
import com.t07g02.blockbuster.controller.menu.MenuInitialController;
import com.t07g02.blockbuster.model.menu.MenuInitial;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;


public class MenuInitialControllerTest {
    private Game game;
    private KeyStroke keyStroke;
    private MenuInitial menuInitial;
    private MenuInitialController controller;
    private long time;

    @BeforeEach
    public void setUp(){
        game = Mockito.mock(Game.class);
        menuInitial = Mockito.mock(MenuInitial.class);
        keyStroke = Mockito.mock(KeyStroke.class);
        controller = new MenuInitialController(menuInitial);
    }

    @Test
    public void stepArrowUpTest() throws IOException {
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowUp);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuInitial).previousEntry();
    }

    @Test
    public void stepArrowDownTest() throws IOException{
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowDown);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuInitial).nextEntry();
    }

    @Test
    public void stepEnterJogarTest() throws IOException{
        Mockito.when(menuInitial.getCurrentEntry()).thenReturn(0);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(ArenaState.class));
    }

    @Test
    public void stepEnterInstrucoesTest() throws IOException{
        Mockito.when(menuInitial.getCurrentEntry()).thenReturn(1);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(MenuInstructionsState.class));
    }

    @Test
    public void stepEnterSairTest() throws IOException{
        Mockito.when(menuInitial.getCurrentEntry()).thenReturn(2);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(null);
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

        Mockito.verify(menuInitial, Mockito.never()).previousEntry();
        Mockito.verify(menuInitial, Mockito.never()).nextEntry();
        Mockito.verify(game, Mockito.never()).setState(Mockito.any());
    }
}
