package com.t07g02.blockbuster.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.menuState.MenuInstructionsState;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInitial;
import com.t07g02.blockbuster.model.menu.MenuInstructions;

import java.io.IOException;


public class MenuInitialController extends Controller<Menu> {
    public MenuInitialController(MenuInitial model) {
        super(model);
    }
    private final int SAIR = 2, INSTRUCOES = 1, JOGAR = 0;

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
                    if (getModel().getCurrentEntry()==SAIR) {
                        game.setState(null);
                    }

                    if (getModel().getCurrentEntry()==JOGAR) {
                        Arena arena = new Arena(77, 45,10,5);
                        ArenaBuilder arenaBuilder = new ArenaBuilder(arena);
                        arenaBuilder.createArena();
                        game.setState(new ArenaState(arena));
                    }

                    if (getModel().getCurrentEntry()==INSTRUCOES) {
                        game.setState(new MenuInstructionsState(new MenuInstructions()));
                    }
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;
            }
        }
    }
}