// Parprogrammering Joelle & Sara
public class Game {

    private Character player;
    private Character computer;

    public Game(Character player, Character computer) {
        this.player = player;
        this.computer = computer;
    }

    public boolean isGameOver() {
        return player.getHp() == 0 || computer.getHp() == 0;
    }

    public void playerAttack() {
        int damage = player.attack();
        computer.takeDamage(damage);

        System.out.println("Du attackerar och gör "
                + damage + " skada!");
        showHp();
    }

    public void computerAttack() {
        int damage = computer.attack();
        player.takeDamage(damage);

        System.out.println("Datorn attackerar och gör "
                + damage + " skada!");
        showHp();
    }

    public void playerSpecialAbility() {
        useSpecialAbility(player, computer);
        showHp();
    }

    public void computerSpecialAbility() {
        useSpecialAbility(computer, player);
        showHp();
    }

    private void useSpecialAbility(Character character, Character opponent) {
        character.specialAbility();

        if (character instanceof Nali) {
            Nali nali = (Nali) character;
            int damage = nali.getSpecialDamage();
            opponent.takeDamage(damage);

            System.out.println(character.getName()
                    + " använder kraftattack och gör "
                    + damage + " skada!");
        } else {
            System.out.println(character.getName()
                    + " använder sin specialförmåga!");
        }
    }

    public void showHp() {
        System.out.println("Spelaren har " + player.getHp() + " HP.");
        System.out.println("Datorn har " + computer.getHp() + " HP.");
    }
}
