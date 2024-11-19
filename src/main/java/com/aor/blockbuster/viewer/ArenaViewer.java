package com.aor.blockbuster.viewer;

import com.aor.blockbuster.model.game.arena.Arena;
import com.aor.blockbuster.model.game.elements.Ball;
import com.aor.blockbuster.model.game.elements.Element;
import com.aor.blockbuster.model.game.elements.Platform;
import com.googlecode.lanterna.screen.Screen;

import java.util.ArrayList;
import java.util.List;

public class ArenaViewer extends Viewer<Arena>{

    protected ArenaViewer(Arena model) {
        super(model);
    }

    @Override
    public void drawModel(Arena model, Screen screen) {
        List<Element> ballList = new ArrayList<Ball>(getModel().getBall());
        List<Element> platformList = new ArrayList<Platform>(getModel().getPlatform());
        List<Element> blocksList = getModel().getBlocks();

        drawElements(screen, blocksList, new BlockViewer());
        drawElements(screen, ballList, new BallViewer());
        drawElements(screen, platformList, new PlatformViewer());
    }
    private void drawElements(Screen screen, List<Element> elements, ElementViewer viewer){
        for(Element element : elements){
            viewer.draw(element, screen);
        }
    }
}
