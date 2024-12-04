package com.t07g02.blockbuster.model.game;

import com.t07g02.blockbuster.model.game.elements.*;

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

    private ArrayList<Element> buildBlocks(int blockWidth, int blockHeight, int blockRows, ArrayList<String> blockNames) {
        int b_y = 0;
        Random random = new Random();
        ArrayList<Element> blocks = new ArrayList<>();
        for(int i = 0; i < arena.getWidth()%blockWidth; i++) {
            int b_x = 0;
            for (int j = 0; j < blockRows; j++) {
                int randomIndex = random.nextInt(blockNames.size()); // Generate a random index
                switch (blockNames.get(randomIndex)){
                    case "normal":
                        blocks.add(new NormalBlock(b_x,b_y));
                        break;
                    case "hard":
                        blocks.add(new HardBlock(b_x,b_y));
                        break;
                    case "explosive":
                        blocks.add(new ExplosiveBlock(b_x,b_y));
                        break;
                    case "horizontal":
                        blocks.add(new HorizontalBlock(b_x,b_y));
                        break;
                    case "fire":
                        blocks.add(new FireBlock(b_x,b_y));
                        break;
                    case "life":
                        blocks.add(new LifeBlock(b_x,b_y));
                        break;
                }
                blockNames.remove(randomIndex);
                b_x += blockWidth;
            }
            b_y+=blockHeight;
        }
        return blocks;
    }
    public void createArena() {
        // TO DO   arena.setBlocks(buildBlocks(11,3, 4, new ArrayList<>(Arrays.asList("normal","normal","normal","normal", "normal", "normal", "normal", "normal", "normal","normal","normal","normal","normal","hard","hard","hard","hard","horizontal","life","explosive","fire"))));
        arena.setBall(new Ball(getArena().getWidth()/2, 30));
        int platSize = 20;
        arena.setPlatform(new Platform(getArena().getWidth()/2-platSize/2, 40, platSize));
    }
}
