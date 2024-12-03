package com.t07g02.blockbuster;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Game {
    private static Game game;
    private Screen screen;
    private State state;

    private final Set<KeyType> pressedKeys = new HashSet<>(); // Armazena teclas pressionadas

    Arena arena = new Arena(75, 45);
    ArenaBuilder arenaBuilder = new ArenaBuilder(arena);

    private Game() {
        try {
            arenaBuilder.createArena();
            state = new ArenaState(arenaBuilder.getArena());
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(75, 45));
            Terminal terminal = terminalFactory.createTerminal();
            screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Game getInstance() {
        if (game == null) {
            game = new Game();
        }
        return game;
    }


        public void run() {
        final int targetFrameRate = 60; // Target 60 FPS
        final long frameTime = 1000 / targetFrameRate; // Milliseconds per frame

        try {
            while (true) {
                long startTime = System.currentTimeMillis(); // Capture the start time

                // Step the state (draw and process inputs)
                state.step(this, screen);

                // Handle key inputs
                KeyStroke keyStroke = state.getNextAction(screen);
                if (keyStroke != null) {
                    if (keyStroke.getKeyType() == KeyType.EOF) {
                        break; // Exit the game on EOF
                    }
                }

                // Calculate elapsed time and adjust to maintain frame rate
                long elapsedTime = System.currentTimeMillis() - startTime;
                if (elapsedTime < frameTime) {
                    Thread.sleep(frameTime - elapsedTime); // Sleep for the remaining frame time
                }
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            try {
                screen.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
