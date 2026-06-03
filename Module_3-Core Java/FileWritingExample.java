// Task 22: Write user input to a text file.

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWritingExample {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter a message: ");
            String text = sc.nextLine();

            try {
                FileWriter writer = new FileWriter("output.txt");
                writer.write(text);
                writer.close();

                System.out.println("Data successfully written to output.txt");

            } catch (IOException e) {
                System.out.println("Error while writing file!");
            }
        }
    }
}
