package com.t07g02.blockbuster.model.menu;

import com.t07g02.blockbuster.model.Position;

import java.util.Arrays;

public class MenuFinal extends Menu{
    public MenuFinal() {
        this.entries = Arrays.asList("Recomeçar", "Menu Inicial");
        titlePosition = new Position(5,5);
        entriesPosition = new Position(42,20);
    }
}
