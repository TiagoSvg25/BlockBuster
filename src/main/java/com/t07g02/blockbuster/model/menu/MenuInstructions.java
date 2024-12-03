package com.t07g02.blockbuster.model.menu;

import java.util.Arrays;
import java.util.List;

public class MenuInstructions {
    private final List<String> entries;

    public MenuInstructions() {
        this.entries = Arrays.asList("Voltar");
    }

    public boolean isSelected() {
        return true;
    }

    public boolean isSelectedVoltar() {
        return isSelected();
    }
}