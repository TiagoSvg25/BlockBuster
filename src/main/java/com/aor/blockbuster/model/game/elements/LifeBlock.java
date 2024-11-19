package com.aor.blockbuster.model.game.elements;

public class LifeBlock implements Block{
    private boolean destroyed;

    public LifeBlock() {
        this.destroyed = false;
    }

    @Override
    public void hit() {
        this.destroyed = true;
        grantExtraLife();
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    private void grantExtraLife() {
        // Lógica para adicionar uma bola extra
    }
}
