package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public abstract class Viewer<T>{
    private final T model;

    protected Viewer(T model) {
        this.model = model;
    }
    public T getModel() {
        return model;
    }

    public void draw(Screen screen) throws IOException {
        screen.clear();
        drawModel(model, screen);
        screen.refresh();
    }

    public abstract void drawModel(T model, Screen screen);

}
