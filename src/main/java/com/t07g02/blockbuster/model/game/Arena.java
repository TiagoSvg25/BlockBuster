package com.t07g02.blockbuster.model.game;

import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.model.game.elements.Platform;

import java.util.ArrayList;
import java.util.List;

public class Arena{
    private int width;
    private int height;
    private List<Block> blocks;// = new ArrayList<Element>();
    private Platform platform;// = new Platform(34, 40, 20);
    private Ball ball; // = new Ball(34, 30);
    private int lifes;

    public Arena(int width, int height){
        this.width = width;
        this.height = height;
        this.lifes = 2;
    }


    public List<Block> getBlocks(){
        return blocks;
    }

    public Platform getPlatform(){
        return platform;
    }

    public Ball getBall(){
        return ball;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setBlocks(List<Block> blocks) {
        this.blocks = blocks;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public void setBall(Ball ball) {
        this.ball = ball;
    }

    public int getLifes() {
        return lifes;
    }

    public void setLifes(int lifes) {
        this.lifes = lifes;
    }
}
