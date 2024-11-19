package com.aor.blockbuster.model.game.elements;

import com.aor.blockbuster.model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;


import java.io.IOException;

public class Platform extends Element{
    private Position position;
    private final int space_size;

    public Platform(int x, int y, int space_size){
        super(x,y);
        this.space_size = space_size;
    }

    private String getRectangleString(){
        return " ".repeat(space_size);
    }

    public void moveLeft() {
        if (position.getX() > 0) {
            position.getLeft();
        }
    }


    public void moveRight() {
        if (position.getX() < (75 - space_size)) {
            position.getRight();
        }
    }


    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(position.getX(),position.getY(), getRectangleString());
    }

}

