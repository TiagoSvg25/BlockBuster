package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.MenuController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.viewer.MenuViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuState extends State<Menu> {
    public MenuState(Menu model) {
        super(model);
    }

    @Override
    public Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}