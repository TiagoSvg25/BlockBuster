package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.MenuPauseController;
import com.t07g02.blockbuster.model.menu.MenuPause;
import com.t07g02.blockbuster.viewer.MenuPauseViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuPauseState extends State<MenuPause>{
    public MenuPauseState(MenuPause model) {
        super(model);
    }

    @Override
    public Viewer<MenuPause> getViewer() {
        return new MenuPauseViewer(getModel());
    }

    @Override
    public Controller<MenuPause> getController() {
        return new MenuPauseController(getModel());
    }
}
