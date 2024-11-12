import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.Random;

public class Block {
    private int x;
    private int y;
    private TextColor textColor;
    public Block(int x, int y){
        this.x = x;
        this.y = y;
        TextColor[] colors = {
                TextColor.Factory.fromString("#f68383"),
                TextColor.Factory.fromString("#91e1fa"),
                TextColor.Factory.fromString("#fbc384"),
                TextColor.Factory.fromString("#f983fb"),
                TextColor.Factory.fromString("#FFA500")
        };

        // Create a Random object to pick a random index from the array
        Random rand = new Random();

        // Choose a random color from the array
        this.textColor = colors[rand.nextInt(colors.length)];
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(textColor);
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));
        graphics.putString(x,y, "|         |");
        graphics.putString(x,y+1, "|         |");
        graphics.putString(x,y+2, "|_________|");
    }

}
