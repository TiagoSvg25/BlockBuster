package com.aor.blockbuster.model.game.elements;

public class HardBlock implements Block{
    private int hits;

    public HardBlock() {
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
