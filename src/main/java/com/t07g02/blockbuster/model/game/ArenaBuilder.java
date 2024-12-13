package com.t07g02.blockbuster.model.game;

import com.t07g02.blockbuster.controller.BlockCollisions.*;
import com.t07g02.blockbuster.model.game.elements.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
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
        int b_y = arena.getPosition().getY();
        Random random = new Random();
        ArrayList<Block> blocks = new ArrayList<>();
        ArrayList<BlockCollision> blockCollisions = new ArrayList<>();
        ArrayList<String> blockNamesCopy;
        blockNamesCopy = new ArrayList<>(blockNames);
        Block block;
        for (int j = 0; j < blockRows; j++) {
            int b_x = arena.getPosition().getX();
            for (int i = 0; i < arena.getWidth() / blockWidth; i++) {
                if(!blockNamesCopy.isEmpty()) {
                    int randomIndex = random.nextInt(blockNamesCopy.size());
                    switch (blockNamesCopy.get(randomIndex)) {
                        case "normal":
                            block = new NormalBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new NormalBlockCollision(arena,block));
                            break;
                        case "hard":
                            block = new HardBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new HardBlockCollision(arena,block));
                            break;
                        case "explosive":
                            block = new ExplosiveBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new ExplosiveBlockCollision(arena,block));
                            break;
                        case "vertical":
                            block = new VerticalBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new VerticalBlockCollision(arena,block));
                            break;
                        case "power":
                            block = new PowerBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new PowerBlockCollision(arena,block));
                            break;
                        case "life":
                            block = new LifeBlock(b_x, b_y);
                            blocks.add(block);
                            blockCollisions.add(new LifeBlockCollision(arena,block));
                            break;
                    }

                    blockNamesCopy.remove(randomIndex);
                    b_x += blockWidth;
                }
                else break;

            }
            b_y += blockHeight;
        }
//        block = new ExplosiveBlock(getArena().getPosition().getX(),30);
//        blocks.add(block);
//        blockCollisions.add(new ExplosiveBlockCollision(arena,block));
//        block = new VerticalBlock(getArena().getPosition().getX(),33);
//        blocks.add(block);
//        blockCollisions.add(new VerticalBlockCollision(arena,block));
        arena.setBlockCollisions(blockCollisions);
        return blocks;
    }


    public static ArrayList<String> getBlockNames(String fileName) throws IOException {
        ArrayList<String> blockNames = new ArrayList<>();


        File file = new File(ArenaBuilder.class.getClassLoader().getResource(fileName).getFile());
        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(" ");
            String blockName = parts[0];
            int count = Integer.valueOf(parts[1]);

            for (int i = 0; i < count; i++) {
                blockNames.add(blockName);
            }
        }
        reader.close();
        return blockNames;
    }

    public void createArena() throws IOException {
        arena.setBlocks(buildBlocks(11,3, 4, getBlockNames("arena.txt")));
        arena.setBall(new Ball(getArena().getPosition().getX()+getArena().getWidth()/2, getArena().getPosition().getY()+ getArena().getHeight()-12));
        int platSize = 20;
        arena.setPlatform(new Platform(getArena().getPosition().getX()+getArena().getWidth()/2-platSize/2, getArena().getPosition().getY()+ getArena().getHeight()-5, platSize));
    }
}
