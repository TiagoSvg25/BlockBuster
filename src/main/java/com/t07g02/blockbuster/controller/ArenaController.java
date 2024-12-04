package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.ArenaState;
import com.t07g02.blockbuster.States.MenuInstructionsState;
import com.t07g02.blockbuster.States.MenuPauseState;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.model.menu.MenuInstructions;
import com.t07g02.blockbuster.model.menu.MenuPause;

public class ArenaController extends Controller<Arena>{
    private BallController ballController;
    private PlatformController platformController;

    public ArenaController(Arena model) {
        super(model);
        this.ballController = new BallController(model);
        this.platformController = new PlatformController(model);

    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key == null) ballController.step(game, null, time);
        else {
            ballController.step(game, null, time);
            platformController.step(game, key, time);
            switch (key.getKeyType()) {
                case KeyType.Escape:
                    MenuPause menuPause = new MenuPause();
                    MenuPauseController.setPausedState(getModel());
                    //MenuPauseController pauseController = new MenuPauseController(menuPause);
                    game.setState(new MenuPauseState(new MenuPause()));
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;
            }
        }
    }
}
