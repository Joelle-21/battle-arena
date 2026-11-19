
import java.util.Scanner;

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

        scanner.close();
    }
}
