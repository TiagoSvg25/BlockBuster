package com.t07g02.blockbuster.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.t07g02.blockbuster.Game;
import com.t07g02.blockbuster.States.MenuWinnerState;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.Arena;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Block;
import com.t07g02.blockbuster.model.menu.MenuWinner;

public class GameplayController extends Controller<Arena>{
    private final int VERTICAL = 0;
    private final int HORIZONTAL = 1;
    private int speed;
    private long timing;

    public GameplayController(Arena model) {
        super(model);
        timing = 0;
        speed = 21;
    }
    @Override
    public void step(Game game, KeyStroke key, long time) {
        if (time - timing >= speed){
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
        Block destroyedBlock = null;
        for (Block block : getModel().getBlocks()){
            if(block.isDestroyed()){
                destroyedBlock = block;
            }
            else{
                Position posBlock = block.getPosition();
                int inversion = checkCollision(posBall,posBlock);
                if(inversion != -1){
                    String blockType = block.destroy();
                    switch (inversion) {
                        case VERTICAL:
                            System.out.println("Vertical");
                            ball.setVelocity_y(-ball.getVelocity_y());
                            break;
                        case HORIZONTAL:
                            System.out.println("Horizontal");
                            ball.setVelocity_x(-ball.getVelocity_x());
                            break;
                    }
                    switch (blockType){
                        case "vertical":
                            for(Block block1 : getModel().getBlocks()){
                                if(block1.getPosition().getX() == block.getPosition().getX()){
                                    block1.destroy();
                                }
                            }
                            break;
                        case "explosive":
                            for(Block block1 : getModel().getBlocks()){
                                Position posBlock1 = block1.getPosition();
                                if(posBlock1.getY() == posBlock.getY() && (posBlock1.getX() == posBlock.getX()-block.getSizeX() || posBlock1.getX() == posBlock.getX() + block.getSizeX())){
                                    block1.destroy();
                                }
                                if(posBlock1.getX() == posBlock.getX() && (posBlock1.getY() == posBlock.getY()-block.getSizeY() || posBlock1.getY() == posBlock.getY() + block.getSizeY())){
                                    block1.destroy();
                                }
                            }
                            break;
                        case "life":
                            getModel().setLifes(getModel().getLifes()+1);
                        default:
                            break;
                    }
                }
            }
        }
        getModel().getBlocks().remove(destroyedBlock);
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
