package com.t07g02.blockbuster.viewer;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.viewer.blockViewer.BlockViewer;

import java.util.List;

public class ArenaViewer extends Viewer<Arena>{

    public ArenaViewer(Arena model) {
        super(model);
    }

    private void drawArenaBorder(Screen screen, Arena model) {
        int x = model.getPosition().getX()-1;
        int y = model.getPosition().getY()-1;
        int width = model.getWidth()+1;
        int height = model.getHeight()+1;
        TextGraphics graphics = screen.newTextGraphics();
        TextGraphics graphicsSides = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphicsSides.setBackgroundColor(TextColor.Factory.fromString("#FFFFFF"));
        for (int i = x; i < x + width; i++) {
            graphics.putString(i, y, String.valueOf(Symbols.SOLID_SQUARE));
            graphics.putString(i, y + height - 1, String.valueOf(Symbols.SOLID_SQUARE));
        }

        for (int i = y; i < y + height; i++) {
            graphicsSides.putString(x, i," ");
            graphicsSides.putString(x + width, i, " ");
        }

        graphics.putString(x, y, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        graphics.putString(x + width , y, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        graphics.putString(x, y + height - 1, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
        graphics.putString(x + width , y + height - 1, String.valueOf(Symbols.SOLID_SQUARE_SMALL));
    }

    @Override
    public void drawModel(Arena model, Screen screen) {
        drawArenaBorder(screen, model);
        drawUI(screen, model);
        drawSingleElement(screen, model.getBall(), new BallViewer());
        drawMultipleBlocks(screen, model.getBlocks(),new BlockViewer());
        drawSingleElement(screen, model.getPlatform(), new PlatformViewer());
    }
    private void drawMultipleBlocks(Screen screen, List<Block> blocks, BlockViewer blockViewer){
        for(Block block : blocks){
            blockViewer.draw(block,screen);
        }
    }
    private void drawSingleElement(Screen screen, Element element, ElementViewer viewer){
        viewer.draw(element,screen);
    }
    private void drawUI(Screen screen, Arena model){
        TextGraphics graphics = screen.newTextGraphics();
        int lives = model.getLifes();
        for(int i = 0; i < lives; i++){
            graphics.putString(model.getPosition().getX()+2*i, model.getPosition().getY()-3,""+Symbols.HEART);
        }
    }
}
