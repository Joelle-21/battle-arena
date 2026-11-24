import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    @Test
    public void testGameContinues() {
        Character player = new Sara();
        Character computer = new Nali();

        Game game = new Game(player, computer);

        assertFalse(game.isGameOver());
    }

    @Test
    public void testGameOver() {
        Character player = new Sara();
        Character computer = new Nali();

        Game game = new Game(player, computer);

        player.takeDamage(1000);

        assertTrue(game.isGameOver());
    }

    // NY KOD START

    @Test
    public void testPlayerWins() {
        Character player = new Sara();
        Character computer = new Nali();

        Game game = new Game(player, computer);

        computer.takeDamage(1000);

        assertTrue(game.hasPlayerWon());
    }

    // NY KOD SLUT
}