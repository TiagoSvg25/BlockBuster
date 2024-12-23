package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.controller.menu.MenuPauseController;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.menu.MenuPause;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class MenuPauseControllerTest {
    private Game game;
    private KeyStroke keyStroke;
    private MenuPause menuPause;
    private MenuPauseController controller;
    private Arena arena;
    private State<Arena> arenaState;
    private long time;


    @BeforeEach
    public void setUp(){
        game = Mockito.mock(Game.class);
        menuPause = Mockito.mock(MenuPause.class);
        keyStroke = Mockito.mock(KeyStroke.class);
        arena = Mockito.mock(Arena.class);
        arenaState = Mockito.mock(ArenaState.class);
        controller = new MenuPauseController(menuPause);

        Mockito.when(game.getState()).thenReturn(arenaState);

    }

    @Test
    public void stepArrowUpTest() throws IOException {
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowUp);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuPause).previousEntry();
    }

    @Test
    public void stepArrowDownTest() throws IOException{
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowDown);

        controller.step(game, keyStroke, time);

        Mockito.verify(menuPause).nextEntry();
    }

    @Test
    public void stepEnterRecomecarTest() throws IOException{
        Mockito.when(menuPause.getCurrentEntry()).thenReturn(1);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(ArenaState.class));
    }

    @Test
    public void stepEnterContinuarTest() throws IOException{
        MenuPauseController.setPausedState(arena, game);

        Mockito.when(menuPause.getCurrentEntry()).thenReturn(0);
        Mockito.when(keyStroke.getKeyType()).thenReturn(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game).setState(Mockito.any(ArenaState.class));
        Mockito.verify(arenaState).setController(Mockito.any());
    }

    @Test
    public void stepEnterMenuInicialTest() throws IOException{
        Mockito.when(menuPause.getCurrentEntry()).thenReturn(2);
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

        Mockito.verify(menuPause, Mockito.never()).previousEntry();
        Mockito.verify(menuPause, Mockito.never()).nextEntry();
        Mockito.verify(game, Mockito.never()).setState(Mockito.any());
    }
}
