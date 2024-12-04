package com.t07g02.blockbuster;

import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.t07g02.blockbuster.model.game.ArenaBuilder;

import java.io.IOException;

public class Game {
    private static Game game;
    private Screen screen;
    private State state;

    Arena arena = new Arena(75,45);
    ArenaBuilder arenaBuilder = new ArenaBuilder(arena);

    private Game(){
        try {
            arenaBuilder.createArena();
            state = new ArenaState(arenaBuilder.getArena());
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



    public void run() throws IOException, InterruptedException {
        while(true) {
            state.step(this, screen);
            Thread.sleep(30);// Perform a game step
            KeyStroke keyStroke = state.getNextAction(screen); // Get the next key input
            if (keyStroke == null) continue; // Skip if no input
            if (keyStroke.getKeyType() == KeyType.EOF) break;
        }
    }

}
