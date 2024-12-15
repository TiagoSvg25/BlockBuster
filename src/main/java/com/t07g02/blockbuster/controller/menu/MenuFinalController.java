package com.t07g02.blockbuster.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.menuState.MenuInitialState;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import com.t07g02.blockbuster.model.menu.MenuInitial;

import java.io.IOException;


public class MenuFinalController extends Controller<Menu> {
    public MenuFinalController(MenuFinal model) {
        super(model);
    }
    private final int MENUINICIAL = 1, RECOMECAR = 0;

    @Override
    public void step(Game game, KeyStroke key, long time) throws IOException {
        if (key != null){
            switch (key.getKeyType()) {
                case KeyType.ArrowUp:
                    getModel().previousEntry();
                    break;
                case KeyType.ArrowDown:
                    getModel().nextEntry();
                    break;
                case KeyType.Enter:

                    if (getModel().getCurrentEntry()==RECOMECAR) {
                        Arena arena = new Arena(77, 45, 10,5);
                        ArenaBuilder arenaBuilder = new ArenaBuilder(arena);
                        arenaBuilder.createArena();
                        game.setState(new ArenaState(arena));
                    }

                    if (getModel().getCurrentEntry()==MENUINICIAL) {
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

