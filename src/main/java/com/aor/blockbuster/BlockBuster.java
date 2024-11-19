package com.aor.blockbuster;

import com.aor.blockbuster.model.game.arena.Arena;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class BlockBuster {
    private static BlockBuster blockBuster;
    private Screen screen;

    Arena arena = new Arena(75,45);

    private void draw() throws IOException{
        screen.clear();
        arena.draw(screen.newTextGraphics());
        screen.refresh();
    }

    private BlockBuster(){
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

        public static BlockBuster getInstance(){
            if (blockBuster == null){
                blockBuster = new BlockBuster();
            }
            return blockBuster;
        }

    public static void main(String[] args) {
        try {
            BlockBuster game = BlockBuster.getInstance();
            game.run();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void processKey(KeyStroke key) throws IOException {
        arena.processKey(key);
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
