import java.io.*;
import java.net.*;

public class Client {

    public static void sendResult(String result) {

        try (Socket socket = new Socket("localhost", 5050);
             PrintWriter writer = new PrintWriter(
                     socket.getOutputStream(), true)) {

            writer.println(result);

            // NY KOD START

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String response = reader.readLine();

            if ("OK".equals(response)) {
                System.out.println("Matchresultatet har sparats!");
            } else {
                System.out.println("Sparningen kunde inte bekräftas.");
            }

            // NY KOD SLUT

        } catch (IOException e) {
            System.out.println("Kunde inte skicka matchresultatet: "
                    + e.getMessage());
        }
    }
}