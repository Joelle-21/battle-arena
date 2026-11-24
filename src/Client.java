import java.io.*;
import java.net.*;

public class Client {

    public static void sendResult(String result) {

        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter writer = new PrintWriter(
                     socket.getOutputStream(), true)) {

            writer.println(result);

        } catch (IOException e) {
            System.out.println("Kunde inte skicka matchresultatet: "
                    + e.getMessage());
        }
    }
}