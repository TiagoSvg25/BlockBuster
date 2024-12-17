package com.t07g02.blockbuster.view;

import com.googlecode.lanterna.TextColor;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.viewer.blockViewer.BlockViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class BlockViewerTest {
    private Block block;
    private Screen screen;
    private TextGraphics graphics;

    @BeforeEach
    public void setUp() {
        block = Mockito.mock(Block.class);
        screen = Mockito.mock(Screen.class);
        graphics = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
    }

    //Teste comportamental
    @Test
    public void blockDraw() {
        BlockViewer blockViewer = new BlockViewer();
        blockViewer.draw(block,screen);

        Mockito.verify(graphics,Mockito.times(1)).setBackgroundColor(TextColor.Factory.fromString(block.getBackgroundColor()));
        Mockito.verify(graphics,Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString(block.getForegroundColor()));
        int j = 0;
        for (String s : block.getSkin()){
            Mockito.verify(graphics,Mockito.times(1)).putString(block.getPosition().getX(), block.getPosition().getY() + j,s);
            j++;
        }
    }
    //Teste especifico do bloco

}
