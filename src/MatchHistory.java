import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MatchHistory {

    public static void showHistory() {

        Path path = Path.of("matchhistory.txt");

        System.out.println("--- Matchhistorik ---");

        try {
            if (Files.exists(path)) {

                for (String result : Files.readAllLines(path)) {
                    System.out.println(result);
                }

            } else {
                System.out.println("Ingen matchhistorik finns ännu.");
            }

        } catch (IOException e) {
            System.out.println("Kunde inte läsa matchhistoriken.");
        }
    }
}