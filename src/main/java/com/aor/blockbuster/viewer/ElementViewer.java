package com.aor.blockbuster.viewer;

import com.googlecode.lanterna.screen.Screen;

import javax.lang.model.element.Element;

public interface ElementViewer {
    void draw(Element element, Screen screen);
}
