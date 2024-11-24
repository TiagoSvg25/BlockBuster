package com.t07g02.blockbuster.model.game.elements;

public class HardBlock extends Block{
    private int hits;

    public HardBlock(int x, int y) {
        super(x,y);
        this.hits = 0;
    }

    @Override
    public void hit(){
        hits++;
    }

    @Override
    public boolean isDestroyed() {
        return hits >= 2;
    }
}
