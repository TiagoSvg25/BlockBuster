package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.menu.MenuLoserController;
import com.t07g02.blockbuster.controller.menu.MenuWinnerController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import com.t07g02.blockbuster.model.menu.MenuLoser;
import com.t07g02.blockbuster.model.menu.MenuWinner;
import com.t07g02.blockbuster.viewer.MenuLoserViewer;
import com.t07g02.blockbuster.viewer.MenuWinnerViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuWinnerState extends MenuFinalState{

    public MenuWinnerState(MenuWinner model) {
        super(model);
    }

    @Override
    public Viewer<Menu> getViewer() {
        return new MenuWinnerViewer((MenuFinal) getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuWinnerController((MenuFinal) getModel());
    }

}
