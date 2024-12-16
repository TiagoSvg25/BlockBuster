package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.menuState.MenuWinnerState;
import com.t07g02.blockbuster.controller.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.menu.MenuWinner;

import java.util.ArrayList;

public class GameplayController extends Controller<Arena>{
    private final int VERTICAL = 0;
    private final int HORIZONTAL = 1;
    private int speed;
    private long timing;
    private ArrayList<BlockCollision> blocksToDestroy = new ArrayList<>();

    public GameplayController(Arena model) {
        super(model);
        timing = 0;
        speed = 21;
    }
    @Override
    public void step(Game game, KeyStroke key, long time) {

        if (time - timing >= speed){
            destroyOneBlock();
            blocksCollision();
            timing = time;
        }
        if (getModel().getBlocks().isEmpty()) {
            game.setState(new MenuWinnerState(new MenuWinner()));
        }

    }

    private void blocksCollision() {
        Position posBall = getModel().getBall().getPosition();
        Ball ball = getModel().getBall();

        for (BlockCollision blockCollision : getModel().getBlockCollisions()){
            Position posBlock = blockCollision.getBlock().getPosition();
            int inversion = checkCollision(posBall,posBlock);
            if(inversion != -1){
                boolean isPowerBall = ball.isPowerBall();
                int blockLives = blockCollision.getBlock().getLifes();

                if (!isPowerBall || blockLives > 1) {
                    deflectBall(inversion);
                }

                if (blockLives <= 1) {
                    blocksToDestroy.add(blockCollision);
                }
                else {
                    blockCollision.destroy();
                }
            }
            if(blockCollision.isDestroyable()){
                blocksToDestroy.add(blockCollision);
            }
        }
    }

    private int checkCollision(Position currBall, Position posBlock) {
        Position prevBall = new Position(currBall.getX()-getModel().getBall().getVelocity_x(), currBall.getY()-getModel().getBall().getVelocity_y());
        int blockLeft = posBlock.getX();
        int blockRight = blockLeft + 10;
        int blockTop = posBlock.getY();
        int blockBottom = blockTop + 3;

        if (prevBall.getY() < blockTop && currBall.getY() >= blockTop &&
                currBall.getX() >= blockLeft && currBall.getX() <= blockRight) {
            return VERTICAL;
        }
        if (prevBall.getY() > blockBottom && currBall.getY() <= blockBottom &&
                currBall.getX() >= blockLeft && currBall.getX() <= blockRight) {
            return VERTICAL;
        }


        if (prevBall.getX() < blockLeft && currBall.getX() >= blockLeft &&
                currBall.getY() >= blockTop && currBall.getY() <= blockBottom) {
            return HORIZONTAL;
        }
        if (prevBall.getX() > blockRight && currBall.getX() <= blockRight &&
                currBall.getY() >= blockTop && currBall.getY() <= blockBottom) {
            return HORIZONTAL;
        }


        if (currBall.getX() >= blockLeft && currBall.getX() <= blockRight &&
                currBall.getY() >= blockTop && currBall.getY() <= blockBottom) {

            int distToLeft = Math.abs(currBall.getX() - blockLeft);
            int distToRight = Math.abs(currBall.getX() - blockRight);
            int distToTop = Math.abs(currBall.getY() - blockTop);
            int distToBottom = Math.abs(currBall.getY() - blockBottom);

            if (Math.min(distToTop, distToBottom) < Math.min(distToLeft, distToRight)) {
                return VERTICAL;
            } else {
                return HORIZONTAL;
            }
        }

        return -1;
    }


    private void deflectBall(int inversion){
        Ball ball = getModel().getBall();
        switch (inversion) {
            case VERTICAL:
                ball.setVelocity_y(-ball.getVelocity_y());
                ball.setPosition(new Position(ball.getPosition().getX(),ball.getPosition().getY() + ball.getVelocity_y()));
                break;
            case HORIZONTAL:
                ball.setVelocity_x(-ball.getVelocity_x());
                ball.setPosition(new Position(ball.getPosition().getX() + ball.getVelocity_x(), ball.getPosition().getY()));
                break;
        }
    }
    private void destroyOneBlock(){
        if(!blocksToDestroy.isEmpty()){
            BlockCollision blockToDelete = blocksToDestroy.get(0);
            getModel().getBlocks().remove(blockToDelete.getBlock());
            getModel().getBlockCollisions().remove(blockToDelete);
            blockToDelete.destroy();
            blocksToDestroy.remove(blockToDelete);
        }
    }
}
