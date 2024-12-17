package com.t07g02.blockbuster;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.controller.PlatformController;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;
import com.t07g02.blockbuster.model.game.elements.Platform;
import net.jqwik.api.*;
import net.jqwik.api.arbitraries.ListArbitrary;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

public class PlatformControllerTest {
    private Arena arena;
    private ArenaBuilder arenabuilder;
    private Platform platform;
    private Game game;
    private PlatformController platformController;
    private long time;

    @BeforeEach
    public void setup() {
        this.arena = new Arena(77, 45,10,5);
        time = System.currentTimeMillis();

        arenabuilder = Mockito.mock(ArenaBuilder.class);
        game = Mockito.mock(Game.class);

        // Mock da arena retornada pelo ArenaBuilder
        Mockito.when(arenabuilder.getArena()).thenReturn(arena);

        // Criação e configuração da plataforma
        platform = new Platform(arena.getWidth() / 2, 40, 20);
        arena.setPlatform(platform);  // A plataforma é associada corretamente à arena

        // Inicializando o controlador com a arena
        platformController = new PlatformController(arena);

        Assertions.assertNotNull(platformController.getModel(), "Arena não foi associada ao controlador.");
        Assertions.assertNotNull(platformController.getModel().getPlatform(), "Plataforma não foi inicializada na arena.");
    }

    @Test
    public void platform_left_movement(){
        Position old_pos;
        Position new_pos;
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowLeft);

        old_pos = platform.getPosition();
        platformController.step(game,keyStroke,time);
        new_pos = platform.getPosition();

        //verifica se andou 3 passos para à esquerda
        Assertions.assertEquals(old_pos.getX() - 3,new_pos.getX());


    }

    @Test
    public void platform_right_movement(){
        Position old_pos;
        Position new_pos;
        KeyStroke keyStroke = new KeyStroke(KeyType.ArrowRight);

        old_pos = platform.getPosition();
        platformController.step(game,keyStroke,time);
        new_pos = platform.getPosition();

        //verifica se andou 3 passos para à direita
        Assertions.assertEquals(old_pos.getX() + 3,new_pos.getX());

    }
    @Provide
    ListArbitrary<KeyStroke> keyMovements() {
        Arbitrary<KeyStroke> keys = Arbitraries.of(
                new KeyStroke(KeyType.ArrowLeft),
                new KeyStroke(KeyType.ArrowRight)
        );
        return keys.list();

    }
    @Property
    void platform_movements(@ForAll("keyMovements") List<KeyStroke> movements){
        platformController = new PlatformController(arena);
        for (KeyStroke keyStroke : movements){
            platformController.step(game,keyStroke,time);
            Assertions.assertTrue(platform.getPosition().getX() >= 0);
            Assertions.assertTrue(platform.getPosition().getX() <= arena.getWidth() - 1);
        }
    }


}
