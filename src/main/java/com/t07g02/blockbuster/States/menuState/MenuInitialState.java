package com.t07g02.blockbuster.States.menuState;

import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.menu.MenuInitialController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInitial;
import com.t07g02.blockbuster.viewer.menuViewer.MenuInitialViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuInitialState extends State<Menu> {
    public MenuInitialState(MenuInitial model) {
        super(model);
    }

    @Override
    public Viewer<Menu> getViewer() {
        return new MenuInitialViewer((MenuInitial) getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuInitialController((MenuInitial) getModel());
    }
}