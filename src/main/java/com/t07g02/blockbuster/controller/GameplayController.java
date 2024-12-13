package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.MenuWinnerState;
import com.t07g02.blockbuster.controller.BlockCollisions.BlockCollision;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.game.elements.Destroyable;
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
                blocksToDestroy.add(blockCollision);
                if(!ball.isPowerBall()) {
                    switch (inversion) {
                        case VERTICAL:
                            ball.setVelocity_y(-ball.getVelocity_y());
                            break;
                        case HORIZONTAL:
                            ball.setVelocity_x(-ball.getVelocity_x());
                            break;
                    }
                }
            }
            if(blockCollision.isDestroyable()){
                blocksToDestroy.add(blockCollision);
            }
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
    private int checkCollision(Position posBall, Position posBlock) {

        if ((posBall.getX() >= posBlock.getX() && posBall.getX() <= posBlock.getX() + 10) &&
            (posBall.getY() >= posBlock.getY() && posBall.getY() <= posBlock.getY() + 3)) {
            if (posBall.getY() == posBlock.getY() || posBall.getY() == posBlock.getY() + 3) {
                return VERTICAL;
            } else {
                return HORIZONTAL;
            }
        }
        else return -1;
    }

}
