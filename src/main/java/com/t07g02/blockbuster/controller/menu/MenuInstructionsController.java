package com.t07g02.blockbuster.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInitial;
import com.t07g02.blockbuster.model.menu.MenuInstructions;

public class MenuInstructionsController extends Controller<Menu> {
    public MenuInstructionsController(MenuInstructions model) {
        super(model);
    }
    private final int VOLTAR = 0;

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key != null) {
            switch (key.getKeyType()) {
                case KeyType.Enter:
                    if (getModel().getCurrentEntry()==VOLTAR) {
                        game.setState(new MenuInitialState(new MenuInitial()));
                    }
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;
            }
        }
    }
}
