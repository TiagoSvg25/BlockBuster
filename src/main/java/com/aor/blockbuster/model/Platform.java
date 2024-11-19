package com.aor.blockbuster.model;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;


import java.io.IOException;

public class Platform {
    private Position position;
    private final int space_size;

    public Platform(int x, int y, int space_size){
        position = new Position(x,y);
        this.space_size = space_size;
    }

    public int getX(){
        return position.getX();
    }

    public int getY(){
        return position.getY();
    }

    public void setX(int x){
        position.setX(x);
    }

    public void setY(int y){
        position.setY(y);
    }

    private String getRectangleString(){
        return " ".repeat(space_size);
    }

    public void moveLeft() {
        if (position.getX() > 0) {
            position.setX(position.getX() - 1);
        }
    }

    public void moveRight() {
        if (position.getX() < (75 - space_size)) {
            position.setX(position.getX() + 1);
        }
    }



    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#D6DEE2"));
        graphics.putString(position.getX(),position.getY(), getRectangleString());
    }

}

