
public class Sara extends Character {

    private boolean defending = false;

    public Sara() {
        super("Sara", 120);
    }

    // Slumpmässig attack mellan 5 och 15
    @Override
    public int attack() {
        return randomDamage(5, 15);
    }

    // Aktiverar försvar
    @Override
    public void specialAbility() {
        defending = true;
    }

    // Halverar nästa skada om försvar är aktivt
    @Override
    public void takeDamage(int damage) {
        if (defending) {
            damage = damage / 2;
            defending = false;
        }
        super.takeDamage(damage);
    }
}

