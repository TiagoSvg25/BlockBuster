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
import com.t07g02.blockbuster.model.menu.MenuInitial;
import com.t07g02.blockbuster.model.menu.MenuPause;

import java.io.IOException;

public class MenuPauseController extends Controller<Menu> {
    private static Arena pausedArena;
    private static Controller<Arena> pausedController;
    private final int MENUINICIAL = 2,  RECOMECAR = 1, CONTINUAR = 0;

    public MenuPauseController(MenuPause model) {
        super(model);
    }

    public static void setPausedState(Arena oldArena, Game game) {
        pausedArena = oldArena;
        pausedController = game.getState().getController();
    }

    @Override
    public void step(Game game, KeyStroke key, long time) throws IOException {
        if (key != null) {
            switch (key.getKeyType()) {
                case KeyType.ArrowUp:
                    getModel().previousEntry();
                    break;
                case KeyType.ArrowDown:
                    getModel().nextEntry();
                    break;
                case KeyType.Enter:
                    if (getModel().getCurrentEntry()==MENUINICIAL) {
                        game.setState(new MenuInitialState(new MenuInitial()));
                    }

                    if (getModel().getCurrentEntry()==RECOMECAR) {
                        Arena arena = new Arena(77, 45,10,5);
                        ArenaBuilder arenaBuilder = new ArenaBuilder(arena);
                        arenaBuilder.createArena();
                        game.setState(new ArenaState(arena));
                    }

                    if (getModel().getCurrentEntry()==CONTINUAR) {
                        game.setState(new ArenaState(pausedArena));
                        game.getState().setController(pausedController);
                    }
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;

            }
        }
    }
}
