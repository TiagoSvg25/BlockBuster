package com.t07g02.blockbuster.States.menuState;

import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.controller.menu.MenuInstructionsController;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInstructions;
import com.t07g02.blockbuster.viewer.menuViewer.MenuInstructionsViewer;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuInstructionsState extends State<Menu> {
    public MenuInstructionsState(MenuInstructions model) {
        super(model);
    }

    @Override
    public Viewer<Menu> getViewer() {
        return new MenuInstructionsViewer((MenuInstructions) getModel());
    }

    @Override
    public Controller<Menu> getController() {
        return new MenuInstructionsController((MenuInstructions) getModel());
    }
}
