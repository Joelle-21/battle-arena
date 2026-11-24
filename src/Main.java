import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Välkommen till Battle Arena!");

        System.out.print("Ange ditt namn: ");
        String playerName = scanner.nextLine();

        System.out.println("Hej " + playerName + "!");
        System.out.println("Välj din karaktär:");
        System.out.println("1. Sara");
        System.out.println("2. Joelle");
        System.out.println("3. Nali");

        System.out.print("Ditt val (1-3): ");
        String choice = scanner.nextLine();

        while (!choice.equals("1") &&
                !choice.equals("2") &&
                !choice.equals("3")) {

            System.out.print("Ogiltigt val. Försök igen: ");
            choice = scanner.nextLine();
        }

        System.out.println("Du valde alternativ " + choice);

        Character player;

        switch (choice) {
            case "1":
                player = new Sara();
                break;
            case "2":
                player = new Joelle();
                break;
            case "3":
                player = new Nali();
                break;
            default:
                throw new IllegalStateException("Ogiltigt val");
        }

        Random random = new Random();

        Character[] characters = {
                new Sara(),
                new Joelle(),
                new Nali()
        };

        Character computer =
                characters[random.nextInt(characters.length)];

        Game game = new Game(player, computer);

        System.out.println("Du spelar som " + player.getName());
        System.out.println("Din motståndare är " + computer.getName());
        System.out.println("Striden börjar!");

        game.showHp();

        while (!game.isGameOver()) {

            System.out.println("Välj handling:");
            System.out.println("1. Attack");
            System.out.println("2. Specialförmåga");

            String actionChoice = scanner.nextLine();

            if (actionChoice.equals("1")) {
                game.playerTurn(Action.ATTACK);
            } else if (actionChoice.equals("2")) {
                game.playerTurn(Action.SPECIAL_ABILITY);
            } else {
                System.out.println("Ogiltigt val. Försök igen.");
                continue;
            }

            if (!game.isGameOver()) {
                game.computerTurn();
            }
        }



        if (game.hasPlayerWon()) {
            System.out.println("Grattis, du vann!");
        } else {
            System.out.println("Du förlorade!");
        }



        String result = playerName
                + " spelade som " + player.getName()
                + " mot " + computer.getName()
                + " - " + (game.hasPlayerWon() ? "Vinst" : "Förlust");



        Client.sendResult(result);

        System.out.println("Vill du visa matchhistoriken? (ja/nej)");

        String historyChoice = scanner.nextLine().trim();

        if (historyChoice.equalsIgnoreCase("ja")) {
            MatchHistory.showHistory();
        }

        scanner.close();
    }
}