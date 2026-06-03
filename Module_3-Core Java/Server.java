import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {

        try {

            // create server socket
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            // accept client connection
            Socket socket = serverSocket.accept();

            System.out.println("Client connected!");

            // input and output streams
            BufferedReader input =
                new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output =
                new PrintWriter(socket.getOutputStream(), true);

            // receive message from client
            String clientMessage = input.readLine();

            System.out.println("Client says: " + clientMessage);

            // send reply
            output.println("Hello Client, message received!");

            // close connections
            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}