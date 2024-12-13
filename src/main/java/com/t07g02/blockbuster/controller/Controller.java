package com.t07g02.blockbuster.controller;


import com.t07g02.blockbuster.Game;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;

public abstract class Controller<T> {
    private final T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }


    public boolean isVisible() {
        return true;
    }

    public abstract void step(Game game, KeyStroke key, long time) throws IOException;

}