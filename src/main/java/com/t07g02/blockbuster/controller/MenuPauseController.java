package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.MenuState;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.ArenaBuilder;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuPause;

public class MenuPauseController extends Controller<MenuPause>{
    private static Arena pausedArena;

    public MenuPauseController(MenuPause model) {
        super(model);
    }

    public static void setPausedState(Arena oldArena) {
        pausedArena = oldArena;
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key != null) {
            switch (key.getKeyType()) {
                case KeyType.ArrowUp:
                    getModel().previousEntry();
                    break;
                case KeyType.ArrowDown:
                    getModel().nextEntry();
                    break;
                case KeyType.Enter:
                    if (getModel().isSelectedSair()) {
                        game.setState(new MenuState(new Menu()));
                    } else if (getModel().isSelectedRecomecar()) {
                        Arena arena = new Arena(75, 45);
                        ArenaBuilder arenaBuilder = new ArenaBuilder(arena);
                        arenaBuilder.createArena();
                        game.setState(new ArenaState(arena));
                    }

                    if (getModel().isSelectedContinuar()) {
                        game.setState(new ArenaState(pausedArena));
                    }
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;

            }
        }
    }
}
