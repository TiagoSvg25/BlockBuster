package com.aor.blockbuster.model.game.arena;

import com.aor.blockbuster.model.game.elements.Block;
import com.aor.blockbuster.model.game.elements.Ball;
import com.aor.blockbuster.model.game.elements.Element;
import com.aor.blockbuster.model.game.elements.NormalBlock;
import com.aor.blockbuster.model.game.elements.Platform;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Arena{
    private int width;
    private int height;
    private List<Element> blocks = new ArrayList<>();
    Platform platform = new Platform(34, 40, 20);
    Ball ball = new Ball(34, 30);

    //private int blocks_size_x = 7;
    //private int blocks_size_y = 3;
    //private int blocks_size = blocks_size_x*blocks_size_y;


    public Arena(int width, int height){
        this.width = width;
        this.height = height;
        this.createBlocks();
    }
    private void createBlocks(){

        int b_y = 0;
        for(int i = 0; i < blocks_size_y; i++) {
            int b_x = 0;
            for (int j = 0; j < blocks_size_x; j++) {
                //Block block = new NormalBlock(b_x, b_y);
                b_x += 11;
                //blocks.add(block);
            }
            b_y+=3;
        }
    }
    public List<Element> getBlocks(){
        return blocks;
    }
    public Platform getPlatform(){
        return platform;
    }

    public Ball getBall(){
        return ball;
    }


    //public void destroyFirstBlock(){
    //    if (blocks_size > 0){
    //        blocks.removeFirst();
    //        blocks_size--;
    //    }
    //}

    public void processKey(KeyStroke key) throws IOException {
        switch (key.getKeyType()) {
            case KeyType.ArrowLeft:
                platform.moveLeft();
                break;
            case KeyType.ArrowRight:
                platform.moveRight();
                break;
        }
    }

    public void draw(TextGraphics graphics) throws IOException {
        platform.draw(graphics);
        for(int i = 0; i < blocks_size; i++){
            blocks.get(i).draw(graphics);
        }
    }

}
