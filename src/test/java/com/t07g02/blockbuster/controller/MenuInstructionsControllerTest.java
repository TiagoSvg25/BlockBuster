package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.controller.menu.MenuInstructionsController;
import com.t07g02.blockbuster.model.menu.MenuInstructions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class MenuInstructionsControllerTest {
    private Game game;
    private KeyStroke keyStroke;
    private MenuInstructions menuInstructions;
    private MenuInstructionsController controller;
    private long time;

    @BeforeEach
    public void setUp(){
        game = Mockito.mock(Game.class);
        menuInstructions = Mockito.mock(MenuInstructions.class);
        keyStroke = Mockito.mock(KeyStroke.class);
        controller = new MenuInstructionsController(menuInstructions);
    }

    @Test
    public void stepEnterVoltarTest() throws IOException{
        Mockito.when(menuInstructions.getCurrentEntry()).thenReturn(0);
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
    public void stepKeyNullTest() throws IOException{
        keyStroke = null;

        controller.step(game, keyStroke, time);

        Mockito.verify(game, Mockito.never()).setState(Mockito.any());
    }

    @Test
    void stepOtherKeyTest() {
        keyStroke = new KeyStroke(KeyType.ArrowUp);

        controller.step(game, keyStroke, time);

        Mockito.verifyNoInteractions(game);
    }

/*    @Test
    void stepEnterTest() {
        Mockito.when(menuInstructions.getCurrentEntry()).thenReturn(1);

        keyStroke = new KeyStroke(KeyType.Enter);

        controller.step(game, keyStroke, time);

        Mockito.verify(game, Mockito.never()).setState(Mockito.any(MenuInitialState.class));
    }*/
}
