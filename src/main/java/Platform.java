import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;


import java.io.IOException;

public class Platform {
    private int x;
    private final int y;
    private final int space_size;

    public Platform(int x, int y, int space_size){
        this.x = x;
        this.y = y;
        this.space_size = space_size;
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

    private String getRectangleString() {
        return " ".repeat(space_size);
    }

    public void moveLeft() {
        if (x > 0) {
            x -= 1;
        }
    }

    public void moveRight() {
        if (x < (75-space_size)) {
            x += 1;
        }
    }

    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(x,y, getRectangleString());
    }

}

