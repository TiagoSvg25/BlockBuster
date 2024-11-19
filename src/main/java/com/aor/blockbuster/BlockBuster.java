package com.aor.blockbuster;

import com.aor.blockbuster.model.game.Game;

import java.io.IOException;

public class BlockBuster {
    public static void main(String[] args) {
        try {
            Game game = new Game();
            game.run();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
