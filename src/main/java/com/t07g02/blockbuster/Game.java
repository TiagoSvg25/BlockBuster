package com.t07g02.blockbuster;

import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.MenuState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.TerminalPosition;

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
import com.t07g02.blockbuster.model.menu.Menu;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Game {

    private static Game game;
    private Screen screen;
    private State state;


    Arena arena = new Arena(75, 45);
    ArenaBuilder arenaBuilder = new ArenaBuilder(arena);

    private Game() {
        try {
            state = new MenuState(new Menu());
            TerminalSize terminalSize = new TerminalSize(75,45 );
            TerminalPosition terminalPosition = new TerminalPosition(10,10);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
            Terminal terminal = terminalFactory.createTerminal();
            screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Game getInstance(){
           if (game == null){
              game = new Game();
          }
           return game;

    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

/*
    public void run() throws IOException{
        while(this.state != null) {
            state.step(this, screen);
        }

        screen.close();
>>>>>>> feature_menu
    }*/

    public void run() {
        final int targetFrameRate = 60; // Target 60 FPS
        final long frameTime = 1000 / targetFrameRate; // Milliseconds per frame
        try {
            while (true) {
                long time = System.currentTimeMillis(); // Capture the start time

                // Step the state (draw and process inputs)
                state.step(this, screen, time);

                // Handle key inputs
                KeyStroke keyStroke = state.getNextAction(screen);
                if (keyStroke != null) {
                    if (keyStroke.getKeyType() == KeyType.EOF) {
                        break; // Exit the game on EOF
                    }
                }

                // Calculate elapsed time and adjust to maintain frame rate
                long elapsedTime = System.currentTimeMillis() - time;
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
