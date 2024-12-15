package com.t07g02.blockbuster.States.menuState;

import com.t07g02.blockbuster.States.State;
import com.t07g02.blockbuster.controller.Controller;
import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import com.t07g02.blockbuster.viewer.Viewer;

public class MenuFinalState extends State<Menu> {
    public MenuFinalState(MenuFinal model){
        super(model);
    }


    @Override
    public Controller<Menu> getController() {
        return null;
    }

    @Override
    public Viewer<Menu> getViewer() {
        return null;
    }
}
