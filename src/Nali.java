// Parprogrammering - Joelle & Sara
public class Nali extends Character {

    private int specialDamage;

    public Nali() {
        super("Nali", 100);
    }

    // Vanlig attack mellan 6 och 16
    @Override
    public int attack() {
        return randomDamage(6, 16);
    }

    // Förbereder en kraftattack
    @Override
    public void specialAbility() {
        specialDamage = randomDamage(15, 30);
    }

    // Hämtar kraftattackens skada
    public int getSpecialDamage() {
        return specialDamage;
    }
}
