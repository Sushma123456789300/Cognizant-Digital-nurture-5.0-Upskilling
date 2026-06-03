import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            System.out.println("Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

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

                // Read message from client
                clientMsg = input.readLine();
                System.out.println("Client: " + clientMsg);

                if (clientMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Client ended chat.");
                    break;
                }

                // Send response to client
                System.out.print("Server: ");
                serverMsg = console.readLine();
                output.println(serverMsg);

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