package com.t07g02.blockbuster.controller;


import com.t07g02.blockbuster.BlockBuster;
import com.googlecode.lanterna.input.KeyStroke;

public abstract class Controller<T> {
    private final T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(BlockBuster game, KeyStroke key);
}