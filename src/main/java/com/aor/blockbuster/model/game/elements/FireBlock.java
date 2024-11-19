package com.aor.blockbuster.model.game.elements;

public class FireBlock implements Block{
    private boolean destroyed;

    public FireBlock() {
        this.destroyed = false;
    }

    @Override
    public void hit() {
        this.destroyed = true;
        activateFireMode();
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    private void activateFireMode() {
        // Ativa o modo de atravessar blocos
    }
}
