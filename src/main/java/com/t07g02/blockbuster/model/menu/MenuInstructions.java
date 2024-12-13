package com.t07g02.blockbuster.model.menu;

import com.t07g02.blockbuster.model.Position;

import java.util.Arrays;
import java.util.List;

public class MenuInstructions extends Menu {

    public MenuInstructions() {
        this.entries = Arrays.asList("Voltar");
        titlePosition = new Position(21,5);
        entriesPosition = new Position(45,18);
    }

}