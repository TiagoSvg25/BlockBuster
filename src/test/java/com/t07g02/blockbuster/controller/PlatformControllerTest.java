package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Platform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class PlatformControllerTest {
    private PlatformController platformController;
    private Arena arena;
    private Platform platform;
    private Game game;
    private long time;

    @BeforeEach
    public void setup(){
        arena = new Arena(77,45,10,5);
        game = Mockito.mock(Game.class);
        time = 20;
        platform = new Platform(20,10,20);
        arena.setPlatform(platform);
        platformController = new PlatformController(arena);
    }

    @Test
    public void platformRightMovement(){
        KeyStroke keyRight = new KeyStroke(KeyType.ArrowRight);
        platformController.step(game,keyRight,time);
        Position actual = platform.getPosition();
        Position expected = new Position(23,10);
        Assertions.assertTrue(actual.equals(expected));
    }

    @Test
    public void platformLeftMovement(){
        KeyStroke keyLeft = new KeyStroke(KeyType.ArrowLeft);
        platformController.step(game,keyLeft,time);
        Position actual = platform.getPosition();
        Position expected = new Position(17,10);
        Assertions.assertEquals(expected.getX(),actual.getX());
    }

    @Test
    public void platformLeftMovementArenaBound(){
        
    }
}
