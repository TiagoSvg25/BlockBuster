package com.aor.blockbuster.model.game.elements;

public class ExplosiveBlock implements Block{
    private boolean destroyed;

    public ExplosiveBlock() {
        this.destroyed = false;
    }

    @Override
    public void hit() {
        this.destroyed = true;
        explodeAdjacentBlocks();
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    private void explodeAdjacentBlocks() {
        // Lógica para eliminar blocos adjacentes no tabuleiro
    }
}
