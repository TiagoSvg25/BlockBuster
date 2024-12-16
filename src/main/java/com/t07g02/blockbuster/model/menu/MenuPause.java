package com.t07g02.blockbuster.model.menu;

import com.t07g02.blockbuster.model.Position;

import java.util.Arrays;
import java.util.List;

public class MenuPause extends Menu {

    public MenuPause() {
        this.entries = Arrays.asList("Continuar", "Recomeçar", "Menu Inicial");
        titlePosition = new Position(23,5);
        entriesPosition = new Position(44,20);

    }

}
