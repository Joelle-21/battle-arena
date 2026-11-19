public class Joelle extends Character {

    public Joelle() {
        super("Joelle", 90);
    }

    // Slumpmässig attack mellan 8 och 18
    @Override
    public int attack() {
        return randomDamage(8, 18);
    }

    // Återställer 15 HP
    @Override
    public void specialAbility() {
        heal(15);
    }
}
