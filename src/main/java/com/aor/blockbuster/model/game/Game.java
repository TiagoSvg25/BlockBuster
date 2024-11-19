package com.aor.blockbuster.model.game;

import com.aor.blockbuster.model.game.arena.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TerminalPosition;
import java.io.IOException;

public class Game {
    private Screen screen;

    Arena arena = new Arena(75,45);


    private void draw() throws IOException{
        screen.clear();
        arena.draw(screen.newTextGraphics());
        screen.refresh();
    }


    private void processKey(KeyStroke key) throws IOException {
        arena.processKey(key);
    }


    public Game(){
        try {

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



    public void run() throws IOException{
        while(true) {
            this.draw();
            KeyStroke key = screen.readInput();
            processKey(key);
            if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q')
                screen.close();
            if ((key.getKeyType() == KeyType.Character && key.getCharacter() == 'm')) {
                arena.destroyFirstBlock();
            }

            if (key.getKeyType() == KeyType.EOF){
                break;
            }

        }
    }

}
