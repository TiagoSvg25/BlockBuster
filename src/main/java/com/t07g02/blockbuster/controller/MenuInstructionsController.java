package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.MenuState;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInstructions;

public class MenuInstructionsController extends Controller<MenuInstructions> {
    public MenuInstructionsController(MenuInstructions model) {
        super(model);
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key != null) {
            switch (key.getKeyType()) {
                case KeyType.Enter:
                    if (getModel().isSelectedVoltar()) {
                        game.setState(new MenuState(new Menu()));
                    }
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;
            }
        }
    }
}
