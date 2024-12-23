package com.t07g02.blockbuster.States.menuState;

import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.menu.MenuPauseController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuPause;
import com.t07g02.blockbuster.viewer.menuViewer.MenuPauseViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuPauseState extends State<Menu> {
    public MenuPauseState(MenuPause model) {
        super(model);
    }

    @Override
    public Viewer<Menu> getViewer() {
        return new MenuPauseViewer((MenuPause) getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuPauseController((MenuPause) getModel());
    }
}
