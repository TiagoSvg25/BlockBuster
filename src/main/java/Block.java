import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class Block {
    private int x;
    private int y;
    private TextColor textColor;
    public Block(int x, int y){
        this.x = x;
        this.y = y;
        this.textColor = TextColor.Factory.fromString("#FFA500");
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
        graphics.putString(x,y, "           ");
        graphics.putString(x,y+1, "           ");
        graphics.putString(x,y+2, "           ");
    }

}
