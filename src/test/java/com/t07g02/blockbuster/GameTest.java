package com.t07g02.blockbuster;

import com.t07g02.blockbuster.States.State;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class GameTest {
    private Game game;
    private State state;

    @BeforeEach
    public void setUp(){
        game = Game.getInstance();
        state = Mockito.mock(State.class);

        game.setState(state);
    }

    @Test
    public void getInstanceTest(){
        Game instance1 = Game.getInstance();
        Game instance2 = Game.getInstance();

        Assertions.assertNotNull(instance1);
        Assertions.assertNotNull(instance2);
        Assertions.assertEquals(instance1, instance2);
    }

    @Test
    public void getStateTest(){
        State newState = Mockito.mock(State.class);
        game.setState(newState);
        Assertions.assertEquals(newState,game.getState());
    }

    @Test
    public void setStateTest(){
        game.setState(state);
        Assertions.assertNotNull(game.getState());
    }

}
