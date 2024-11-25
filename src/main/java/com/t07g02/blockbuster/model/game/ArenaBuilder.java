package com.t07g02.blockbuster.model.game;

import com.t07g02.blockbuster.model.game.elements.*;
import com.t07g02.blockbuster.viewer.NormalBlockViewer;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class ArenaBuilder {
    private Arena arena;
    public ArenaBuilder(Arena arena){
        this.arena = arena;
    }

    public Arena getArena() {
        return arena;
    }

    private ArrayList<Block> buildBlocks(int blockWidth, int blockHeight, int blockRows, ArrayList<String> blockNames) {
        int b_y = 0;
        Random random = new Random();
        ArrayList<Block> blocks = new ArrayList<>();
        ArrayList<String> blockNamesCopy = new ArrayList<>(blockNames); // Create a copy of blockNames
        blockNamesCopy = new ArrayList<>(blockNames);
        for (int j = 0; j < blockRows; j++) {
            int b_x = 0; // Reset x-coordinate for each row
            for (int i = 0; i < arena.getWidth() / blockWidth; i++) {
                if(blockNamesCopy.size()>0) {
                    int randomIndex = random.nextInt(blockNamesCopy.size());
                    switch (blockNamesCopy.get(randomIndex)) {
                        case "normal":
                            blocks.add(new NormalBlock(b_x, b_y));
                            break;
                        case "hard":
                            blocks.add(new HardBlock(b_x, b_y));
                            break;
                        case "explosive":
                            blocks.add(new ExplosiveBlock(b_x, b_y));
                            break;
                        case "horizontal":
                            blocks.add(new HorizontalBlock(b_x, b_y));
                            break;
                        case "fire":
                            blocks.add(new FireBlock(b_x, b_y));
                            break;
                        case "life":
                            blocks.add(new LifeBlock(b_x, b_y));
                            break;
                        default:
                            break;
                    }

                    blockNamesCopy.remove(randomIndex); // Remove used block name
                    b_x += blockWidth;
                }
                else break;

            }
            b_y += blockHeight;
        }
        return blocks;
    }
    public void createArena() {
        arena.setBlocks(buildBlocks(11,3, 4, new ArrayList<>(Arrays.asList("life","normal","normal","normal", "normal", "normal", "normal", "normal", "normal","normal","normal","normal","normal","normal","normal","normal", "normal", "normal", "normal", "normal", "normal","normal","normal","normal","normal","normal","normal","normal"))));//,"hard","hard","hard","hard","horizontal","life","explosive","fire"))));
        arena.setBall(new Ball(34, 30));
        arena.setPlatform(new Platform(34, 40, 20));
    }
}
