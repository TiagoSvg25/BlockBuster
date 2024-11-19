package com.aor.blockbuster.model.game.elements;

import javax.lang.model.element.Element;

public interface Block extends Element {
    void hit();
    boolean isDestroyed();
}
