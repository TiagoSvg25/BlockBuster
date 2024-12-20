package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuPauseState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.model.game.Arena;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class ArenaControllerTest {
    private Arena arena;
    private Game game;
    private ArenaController arenaController;
    private BallController ballController;
    private PlatformController platformController;
    private GameplayController gameplayController;
    private State state;
    private long time;
    private KeyStroke key;

    @BeforeEach
    public void setup() {
        key = null;
        time = 0;
        arena = Mockito.mock(Arena.class);
        game = Mockito.mock(Game.class);
        state = Mockito.mock(State.class);

        ballController = Mockito.mock(BallController.class);
        platformController = Mockito.mock(PlatformController.class);
        gameplayController = Mockito.mock(GameplayController.class);

        arenaController = new ArenaController(arena, ballController, platformController, gameplayController);

        when(game.getState()).thenReturn(state);

        when(state.getController()).thenReturn(arenaController);
    }

    @Test
    public void testStepNull() {
        arenaController.step(game, null, time);

        verify(ballController, times(1)).step(game, key, time);
        verify(gameplayController, times(1)).step(game, key, time);
        verify(platformController, never()).step(game, key, time);
    }

    @Test
    public void testStepEsc() {
        key = new KeyStroke(KeyType.Escape);

        arenaController.step(game, key, time);

        verify(ballController, times(1)).step(game, null, time);
        verify(gameplayController, times(1)).step(game,null, time);
        verify(platformController, times(1)).step(game, key, time);

        verify(game, times(1)).setState(Mockito.any(MenuPauseState.class));
    }

    @Test
    public void testStepWithEOFKey() {
        key = new KeyStroke(KeyType.EOF);

        arenaController.step(game, key, time);

        verify(ballController, times(1)).step(game, null, time);
        verify(gameplayController, times(1)).step(game, null, time);
        verify(platformController, times(1)).step(game, key, time);

        verify(game, times(1)).setState(null);
    }

    @Test
    public void testStepWithOtherKey() {
        key = new KeyStroke(KeyType.ArrowLeft); // Example key

        arenaController.step(game, key, time);

        verify(ballController, times(1)).step(game, null, time);
        verify(gameplayController, times(1)).step(game, null, time);
        verify(platformController, times(1)).step(game, key, time);
    }
}
