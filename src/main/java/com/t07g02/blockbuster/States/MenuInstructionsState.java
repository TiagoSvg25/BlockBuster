package com.t07g02.blockbuster.States;

import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.MenuController;
import com.t07g02.blockbuster.controller.MenuInstructionsController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInstructions;
import com.t07g02.blockbuster.viewer.MenuInstructionsViewer;
import com.t07g02.blockbuster.viewer.MenuViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuInstructionsState extends State<MenuInstructions> {
    public MenuInstructionsState(MenuInstructions model) {
        super(model);
    }

    @Override
    public Viewer<MenuInstructions> getViewer() {
        return new MenuInstructionsViewer(getModel());
    }

    @Override
    public Controller<MenuInstructions> getController() {
        return new MenuInstructionsController(getModel());
    }
}
