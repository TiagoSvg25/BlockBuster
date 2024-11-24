package com.t07g02.blockbuster.model.game.elements;


public abstract class Block extends Element {
    private boolean destroyed;

    public Block(int x, int y) {
        super(x, y);
        this.destroyed = false;
    }

    public void hit() {
        this.destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }
}
