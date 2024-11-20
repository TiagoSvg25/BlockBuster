package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.arena.Arena;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;

import java.util.List;

public class ArenaViewer extends Viewer<Arena>{

    public ArenaViewer(Arena model) {
        super(model);
    }

    @Override
    public void drawModel(Arena model, Screen screen) {

        //List<Element> blocksList = getModel().getBlocks();

        //drawMultipleElements(screen, blocksList, new BlockViewer());
        drawSingleElement(screen, getModel().getBall(), new BallViewer());
        drawSingleElement(screen, getModel().getPlatform(), new PlatformViewer());
    }
    private void drawMultipleElements(Screen screen, List<Element> elements, ElementViewer viewer){
        for(Element element : elements){
            viewer.draw(element, screen);
        }
    }
    private void drawSingleElement(Screen screen, Element element, ElementViewer viewer){
        System.out.println("tentou desenhar a arena");
        viewer.draw(element,screen);
    }
}
