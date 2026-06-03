import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try {

            // connect to server
            Socket socket = new Socket("localhost", 5000);

            // input and output streams
            BufferedReader input =
                new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output =
                new PrintWriter(socket.getOutputStream(), true);

            // send message to server
            output.println("Hello Server!");

            // receive reply from server
            String serverMessage = input.readLine();

            System.out.println("Server says: " + serverMessage);

            // close socket
            socket.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}