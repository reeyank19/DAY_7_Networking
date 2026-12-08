import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        final int PORT = 5000;

        try (Socket socket = new Socket("localhost", PORT);
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {

            output.println("Hello Server!");
            String response = input.readLine();
            System.out.println("Server says: " + response);

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
