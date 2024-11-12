import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TerminalPosition;

import java.io.IOException;
import java.util.ArrayList;

public class Game {
    private Screen screen;
    private ArrayList<Block> blocks = new ArrayList<>();
    private int blocks_size = 5;
    public Game(){
        try {
            int b_x = 0;
            int b_y = 0;
            for(int i = 0; i < blocks_size; i ++){
                Block block = new Block(b_x,b_y);
                b_x+=11;
                blocks.add(block);
            }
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

    private void destroyFirstBlock(){
        if (blocks_size > 0){
            blocks.removeFirst();
            blocks_size--;
        }
    }
    private void draw() throws IOException{
        screen.clear();
        for(int i = 0; i < blocks_size; i++){
            blocks.get(i).draw(screen.newTextGraphics());
        }
        screen.refresh();
    }

    public void run() throws IOException{
        while(true) {
            this.draw();
            KeyStroke key = screen.readInput();
            if ((key.getKeyType() == KeyType.Character && key.getCharacter() == 'q')) {
                screen.close();
                break;
            }
            else if ((key.getKeyType() == KeyType.Character && key.getCharacter() == 'm')) {
                destroyFirstBlock();
            }

        }
    }
}
