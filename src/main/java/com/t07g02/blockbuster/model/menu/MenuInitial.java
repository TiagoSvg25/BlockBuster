package com.t07g02.blockbuster.model.menu;

import com.t07g02.blockbuster.model.Position;

import java.util.Arrays;
import java.util.List;

public class MenuInitial extends Menu{

    public MenuInitial() {
        this.entries = Arrays.asList("Jogar", "Instruções", "Sair");
        titlePosition = new Position(5,5);
        entriesPosition = new Position(32,20);
    }
}