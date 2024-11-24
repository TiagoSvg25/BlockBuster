package com.t07g02.blockbuster.viewer;

import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;

import java.util.List;

public class ArenaViewer extends Viewer<Arena>{

    public ArenaViewer(Arena model) {
        super(model);
    }

    @Override
    public void drawModel(Arena model, Screen screen) {
        drawMultipleBlocks(screen, getModel().getBlocks());
        drawSingleElement(screen, getModel().getBall(), new BallViewer());
        drawSingleElement(screen, getModel().getPlatform(), new PlatformViewer());
    }
    private void drawMultipleBlocks(Screen screen, List<Block> blocks){
        for(Block block : blocks){
            block.getBlockViewer().draw(block, screen);
        }
    }
    private void drawSingleElement(Screen screen, Element element, ElementViewer viewer){
        System.out.println("tentou desenhar a arena");
        viewer.draw(element,screen);
    }
}
