package com.t07g02.blockbuster.model.game.elements;

import com.t07g02.blockbuster.model.Position;

public class Platform extends Element{
    private Position position;
    private final int space_size;

    public Platform(int x, int y, int space_size){
        super(x,y);
        this.space_size = space_size;
    }

    public int getSpace_size() {
        return space_size;
    }

}

