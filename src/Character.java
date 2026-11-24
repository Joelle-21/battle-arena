
import java.util.Random;

public abstract class Character implements SpecialAbility {

    private String name;
    private int hp;
    private int maxHp;

    public Character(String name, int maxHp) {
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
    }

    // Hämtar karaktärens namn
    public String getName() {
        return name;
    }

    // Hämtar nuvarande HP
    public int getHp() {
        return hp;
    }

    // Hämtar maximalt HP
    public int getMaxHp() {
        return maxHp;
    }

    // Kontrollerar om karaktären lever
    public boolean isAlive() {
        return hp > 0;
    }

    // Minskar HP när karaktären tar skada
    public void takeDamage(int damage) {
        hp = Math.max(0, hp - Math.max(0, damage));
    }

    // Återställer HP utan att överskrida maxHp
    public void heal(int amount) {
        hp = Math.min(maxHp, hp + Math.max(0, amount));
    }

    // Slumpmässig attack mellan min och max
    protected int randomDamage(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    // Varje karaktär bestämmer sin egen attack
    public abstract int attack();

    // Varje karaktär har en specialförmåga
    public abstract void specialAbility();
}


