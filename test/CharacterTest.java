import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CharacterTest {

    @Test
    public void testTakeDamage() {
        Character character = new Sara();

        int startHp = character.getHp();

        character.takeDamage(10);

        assertEquals(startHp - 10, character.getHp());
    }

    // NY KOD START

    @Test
    public void testHpCannotBeNegative() {
        Character character = new Sara();

        character.takeDamage(1000);

        assertEquals(0, character.getHp());
    }

    @Test
    public void testHealCannotExceedMaxHp() {
        Character character = new Sara();

        character.heal(1000);

        assertEquals(character.getMaxHp(), character.getHp());
    }

    // NY KOD SLUT
}