package com.aor.blockbuster.model.game.elements;

public class HorizontalBlock implements Block{
    private boolean destroyed;

    public HorizontalBlock() {
        this.destroyed = false;
    }

    @Override
    public void hit() {
        this.destroyed = true;
        destroyRow();
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    private void destroyRow() {
        // Lógica para eliminar todos os blocos na mesma linha
    }
}
