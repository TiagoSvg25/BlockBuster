package com.t07g02.blockbuster;

import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.States.State;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.t07g02.blockbuster.model.menu.MenuInitial;

import java.io.IOException;

public class Game {

    private static Game game;
    private Screen screen;
    private State state;


    private Game() {
        try {
            state = new MenuInitialState(new MenuInitial());

            TerminalSize terminalSize = new TerminalSize(97,55);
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

    public void run() {
        final int targetFrameRate = 60;
        final long frameTime = 1000 / targetFrameRate;
        try {
            while (true) {
                long time = System.currentTimeMillis();

                state.step(this, screen, time);

                if (state==null) {break;}

                KeyStroke keyStroke = state.getNextAction(screen);
                if (keyStroke != null) {
                    if (keyStroke.getKeyType() == KeyType.EOF) {
                        break;
                    }
                }


                long elapsedTime = System.currentTimeMillis() - time;
                if (elapsedTime < frameTime) {
                    Thread.sleep(frameTime - elapsedTime);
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
