package com.t07g02.blockbuster.states;

import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.controller.ArenaController;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.viewer.ArenaViewer;
import com.googlecode.lanterna.input.KeyStroke;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class ArenaStateTest {
    private Arena arena;
    private ArenaState arenaState;
    private Screen screen;
    private Game game;

    @BeforeEach
    public void setUp(){
        arena = new Arena(77, 45, 10, 5);
        arenaState = new ArenaState(arena);
        screen = Mockito.mock(Screen.class);
        game = Mockito.mock(Game.class);
    }

    @Test
    public void getModelTest(){
        Assertions.assertEquals(arena, arenaState.getModel());
    }

    @Test
    public void getControllerTest(){
        Assertions.assertEquals(arena, arenaState.getModel());
    }

    @Test
    public void setControllerTest(){
        ArenaController newController = Mockito.mock(ArenaController.class);
        arenaState.setController(newController);
        Assertions.assertNotNull(arenaState.getController());
    }

    @Test
    public void getViewerTest(){
        Assertions.assertTrue(arenaState.getViewer() instanceof ArenaViewer);
    }

    @Test
    public void getNextActionTest() throws IOException {
        KeyStroke keyStroke = Mockito.mock(KeyStroke.class);

        Mockito.when(screen.pollInput()).thenReturn(keyStroke);
        KeyStroke result = arenaState.getNextAction(screen);
        Assertions.assertEquals(keyStroke, result);
        Mockito.verify(screen, Mockito.times(1)).pollInput();
    }

}
