
public class Nali extends Character {

    public Nali() {
        super("Nali", 100);
    }

    // Slumpmässig attack mellan 6 och 16
    @Override
    public int attack() {
        return randomDamage(6, 16);
    }

    // Kraftattack som gör mellan 15 och 30 skada
    @Override
    public void specialAbility() {
        int damage = randomDamage(15, 30);
        System.out.println("Nali använder kraftattack och gör "
                + damage + " skada!");
    }
}

