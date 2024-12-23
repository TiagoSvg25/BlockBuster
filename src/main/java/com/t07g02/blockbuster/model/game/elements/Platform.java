package com.t07g02.blockbuster.model.game.elements;

public class Platform extends Element{
    private final int space_size;

    public Platform(int x, int y, int space_size){
        super(x,y);
        this.space_size = space_size;
    }

    public int getSpace_size() {
        return space_size;
    }

}

