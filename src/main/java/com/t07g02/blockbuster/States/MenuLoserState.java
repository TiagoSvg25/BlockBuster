package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.menu.MenuFinalController;
import com.t07g02.blockbuster.controller.menu.MenuLoserController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import com.t07g02.blockbuster.model.menu.MenuLoser;
import com.t07g02.blockbuster.viewer.MenuFinalViewer;
import com.t07g02.blockbuster.viewer.MenuLoserViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuLoserState extends MenuFinalState{

    public MenuLoserState(MenuLoser model) {
        super(model);
    }
    @Override
    public Viewer<Menu> getViewer() {
        return new MenuLoserViewer((MenuFinal) getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuLoserController((MenuFinal) getModel());
    }

}
