package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t07g02.blockbuster.model.menu.MenuFinal;

public class MenuWinnerViewer extends MenuFinalViewer{
    public MenuWinnerViewer(MenuFinal model) {
        super(model);
    }

    @Override
    protected void drawTitle(TextGraphics graphics){
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        graphics.putString(getModel().titlePosition.getX(), getModel().titlePosition.getY(), "PARABÉNS, GANHASTE!");
    }
}
