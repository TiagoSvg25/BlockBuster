package com.aor.blockbuster.States;

public class MenuState extends State<Menu>{
    public MenuState(Menu menu){
        super(menu);

    }

    @Override
    public Controller<T> getGet_controller() {
        return null;
    }

    @Override
    public Viewer<T> getGetViewer() {
        return null;
    }
}
