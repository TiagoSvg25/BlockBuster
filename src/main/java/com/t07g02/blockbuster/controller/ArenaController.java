package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyType;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuPauseState;
import com.t07g02.blockbuster.controller.menu.MenuPauseController;
import com.t07g02.blockbuster.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.model.menu.MenuPause;

public class ArenaController extends Controller<Arena>{
    private GameplayController gameplayController;
    private BallController ballController;
    private PlatformController platformController;

    public ArenaController(Arena model) {
        super(model);
        this.ballController = new BallController(model);
        this.platformController = new PlatformController(model);
        this.gameplayController = new GameplayController(model);
    }

    public ArenaController(Arena model, BallController ballController, PlatformController platformController, GameplayController gameplayController) {
        super(model);
        this.ballController = ballController;
        this.platformController = platformController;
        this.gameplayController = gameplayController;
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (key == null){
            ballController.step(game, null, time);
            gameplayController.step(game,null,time);
        }
        else {
            ballController.step(game, null, time);
            gameplayController.step(game,null,time);
            platformController.step(game, key, time);

            switch (key.getKeyType()) {
                case KeyType.Escape:
                    MenuPauseController.setPausedState(getModel(), game);
                    game.setState(new MenuPauseState(new MenuPause()));
                    break;

                case KeyType.EOF:
                    game.setState(null);
                    break;
            }
        }
    }
}
