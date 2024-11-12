import com.googlecode.lanterna.graphics.TextGraphics;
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

    Platform platform = new Platform(34, 40, 20);


    private void draw() throws IOException{
        screen.clear();
        TextGraphics graphics = screen.newTextGraphics();
        platform.draw(graphics);
        screen.refresh();
    }


    private void processKey(KeyStroke key) throws IOException {
        switch (key.getKeyType()) {
            case KeyType.ArrowLeft:
                platform.moveLeft();
                break;
            case KeyType.ArrowRight:
                platform.moveRight();
                break;
            case KeyType.Character:
                if ('q' == key.getCharacter()) {
                    screen.close();
                }
        }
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
            if (key.getKeyType() == KeyType.EOF){
                break;
            }
        }
    }

}
