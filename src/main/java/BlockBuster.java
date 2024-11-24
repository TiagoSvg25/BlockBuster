import com.t07g02.blockbuster.Game;

import java.io.IOException;

public class BlockBuster {
    public static void main(String[] args) throws IOException {
        Game new_game = Game.getInstance();
        new_game.run();
    }
}
