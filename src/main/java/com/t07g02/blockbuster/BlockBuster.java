package com.t07g02.blockbuster;

import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.model.game.arena.Arena;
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
    private State state;

    Arena arena = new Arena(75,45);


    public BlockBuster(){
        try {
            state = new ArenaState(arena);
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

//        public static BlockBuster getInstance(){
//            if (blockBuster == null){
//                blockBuster = new BlockBuster();
//            }
//            return blockBuster;
//        }


//    public static void main(String[] args) {
//        try {
//            BlockBuster game = BlockBuster.getInstance();
//            game.run();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }


    public void run() throws IOException{
        while(true) {
            state.step(this, screen);
            if (state.getNextAction(screen).getKeyType()==KeyType.EOF) break;
        }
    }

}
