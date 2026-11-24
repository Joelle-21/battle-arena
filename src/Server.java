import java.io.*;
import java.net.*;
import java.nio.file.*;

public class Server {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5050)) {

            System.out.println("Servern har startat!");

            while (true) {
                Socket client = server.accept();

                new Thread(() -> handleClient(client)).start();
            }

        } catch (IOException e) {
            System.out.println("Serverfel: " + e.getMessage());
        }
    }

    private static synchronized void handleClient(Socket client) {
        try (Socket socket = client;
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {


            PrintWriter writer = new PrintWriter(
                    socket.getOutputStream(), true);


            String result = reader.readLine();

            if (result != null) {
                Files.writeString(
                        Path.of("matchhistory.txt"),
                        result + System.lineSeparator(),
                        StandardOpenOption.CREATE,
                        StandardOpenOption.APPEND
                );

                System.out.println("Matchresultat sparat!");


                writer.println("OK");

            }

        } catch (IOException e) {
            System.out.println("Fel vid sparning: " + e.getMessage());
        }
    }
}