import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 5000)) {

            System.out.println("Connected to server!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true
            );

            BufferedReader console = new BufferedReader(
                    new InputStreamReader(System.in)
            );

            String clientMsg, serverMsg;

            while (true) {

                // Send message to server
                System.out.print("Client: ");
                clientMsg = console.readLine();
                output.println(clientMsg);

                if (clientMsg.equalsIgnoreCase("bye")) {
                    break;
                }

                // Read response from server
                serverMsg = input.readLine();
                System.out.println("Server: " + serverMsg);

                if (serverMsg.equalsIgnoreCase("bye")) {
                    break;
                }
            }

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}