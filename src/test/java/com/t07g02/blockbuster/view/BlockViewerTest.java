package com.t07g02.blockbuster.view;

import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.elements.*;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.viewer.blockViewer.BlockViewer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;


public class BlockViewerTest {
    private Block block;
    private Screen screen;
    private TextGraphics graphics;
    private NormalBlock normalBlock;
    private HardBlock hardBlock;
    private ExplosiveBlock explosiveBlock;
    private VerticalBlock verticalBlock;
    private PowerBlock powerBlock;
    private LifeBlock lifeBlock;
    private BlockViewer blockViewer;
    @BeforeEach
    public void setUp() {
        blockViewer = new BlockViewer();
        block = Mockito.mock(Block.class);
        screen = Mockito.mock(Screen.class);
        graphics = Mockito.mock(TextGraphics.class);

        powerBlock = new PowerBlock(18,18);
        verticalBlock = new VerticalBlock(15,16);
        explosiveBlock = new ExplosiveBlock(20,12);
        normalBlock = new NormalBlock(10,10);
        hardBlock = new HardBlock(10,4);
        lifeBlock = new LifeBlock(14,21);

        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
    }

    //Teste comportamental
    @Test
    public void blockcolor() {
        blockViewer.draw(block,screen);

        Mockito.verify(graphics,Mockito.times(1)).setBackgroundColor(TextColor.Factory.fromString(block.getBackgroundColor()));
        Mockito.verify(graphics,Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString(block.getForegroundColor()));
        int j = 0;
        for (String s : block.getSkin()){
            Mockito.verify(graphics,Mockito.times(1)).putString(block.getPosition().getX(), block.getPosition().getY() + j,s);
            j++;
        }
    }
    //Testes especifico para desenho de blocos

    @Test
    public void drawNormalBlockTest(){
        blockViewer.draw(normalBlock,screen);
        ArrayList<String> design = normalBlock.getSkin();
        for (int i = 0; i < 3;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(normalBlock.getPosition().getX(), normalBlock.getPosition().getY() + i,design.get(i));
        }
    }

    @Test
    public void drawHardBlockTest(){
        if (hardBlock.getLifes() == 2){
            blockViewer.draw(hardBlock,screen);
            ArrayList<String> design = hardBlock.getSkin();
            for (int i = 0; i < 3;i++){
                Mockito.verify(graphics,Mockito.times(1)).putString(hardBlock.getPosition().getX(), hardBlock.getPosition().getY() + i,design.get(i));
            }
        }
        hardBlock.setLifes(1);
        if (hardBlock.getLifes() == 1){
            blockViewer.draw(hardBlock,screen);
            ArrayList<String> design = hardBlock.getSkin();
            for (int i = 0; i < 3;i++){
                Mockito.verify(graphics,Mockito.times(1)).putString(hardBlock.getPosition().getX(), hardBlock.getPosition().getY() + i,design.get(i));
            }
        }
    }

    @Test
    public void drawExplosiveBlockTest(){
        blockViewer.draw(explosiveBlock,screen);
        ArrayList<String> design = explosiveBlock.getSkin();
        for (int i = 0; i < 3;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(explosiveBlock.getPosition().getX(), explosiveBlock.getPosition().getY() + i,design.get(i));
        }

    }

    @Test
    public void drawVerticalBlockTest(){
        blockViewer.draw(verticalBlock,screen);
        ArrayList<String> design = verticalBlock.getSkin();
        for (int i = 0; i < 3;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(verticalBlock.getPosition().getX(), verticalBlock.getPosition().getY() + i,design.get(i));
        }
    }

    @Test
    public void drawPowerBlock(){
        blockViewer.draw(powerBlock,screen);
        ArrayList<String> design = powerBlock.getSkin();
        for (int i = 0; i < 3;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(powerBlock.getPosition().getX(), powerBlock.getPosition().getY() + i,design.get(i));
        }
    }

    @Test
    public void drawLifeBlock(){
        blockViewer.draw(lifeBlock,screen);
        ArrayList<String> design = lifeBlock.getSkin();
        for (int i = 0; i < 3;i++){
            Mockito.verify(graphics,Mockito.times(1)).putString(lifeBlock.getPosition().getX(), lifeBlock.getPosition().getY() + i,design.get(i));
        }
    }
}
