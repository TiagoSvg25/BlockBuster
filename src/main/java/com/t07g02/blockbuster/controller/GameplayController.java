package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;

public class GameplayController extends Controller<Arena>{
    private final int VERTICAL = 0;
    private final int HORIZONTAL = 1;
    private int speed;
    private long timing;
    public GameplayController(Arena model) {
        super(model);
        timing = 0;
        speed = 15;
    }

    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (time - timing >= speed * getModel().getBall().getVelocity_mod()) {
            blocksCollision();
            timing = time;
        }

    }

    private void blocksCollision() {
        Position posBall = getModel().getBall().getPosition();
        Ball ball = getModel().getBall();
        for (Block block : getModel().getBlocks()){
            Position posBlock = block.getPosition();
            int inversion = checkCollision(posBall,posBlock);
            System.out.println(inversion);
            switch (inversion){
                case VERTICAL:
                    ball.setVelocity_y(-ball.getVelocity_y());
                    break;
                case HORIZONTAL:
                    ball.setVelocity_x(-ball.getVelocity_x());
                    break;
                default:
                    break;
            }
        }
    }

    private int checkCollision(Position posBall, Position posBlock) {

        if ((posBall.getX() >= posBlock.getX() && posBall.getX() <= posBlock.getX() + 10) &&
                (posBall.getY() >= posBlock.getY() && posBall.getY() <= posBlock.getY() + 3)) {
            System.out.println(posBlock.getX() + ", " + posBlock.getY() + ": " + posBall.getX() + ", " + posBall.getY());
            if (posBall.getY() == posBlock.getY() || posBall.getY() == posBlock.getY() + 3) {
                return VERTICAL;
            } else {
                return HORIZONTAL;
            }
        }
        else return -1;
    }
}
