import com.googlecode.lanterna.terminal.swing.TerminalScrollController;
import com.t07g02.blockbuster.Game;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BlockBusterTest {

    @Test
    public void testSingletonBlockbuster(){
        Game game = Game.getInstance();
        Game expected = Game.getInstance();
        Assertions.assertEquals(expected,game);
    }
    // teste para verificar se o singleton funciona corretamente

    @Test
    public void testNotNullBlockbuster(){
        Game game = Game.getInstance();
        Assertions.assertNotNull(game);
    }
    //teste para verificar se a instância criada não é nula

    @Test
    public void testMultipleInstances(){
        Game game1 = Game.getInstance();
        Game game2 = Game.getInstance();
        Assertions.assertEquals(game1,game2);
    }
    //teste que verifica se a criação de muitas instâncias leva à mesma e única instância
}
