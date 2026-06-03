// Task 23: Read and display the contents of output.txt.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadingExample {

    public static void main(String[] args) {

        try {
            File file = new File("output.txt");
            Scanner sc = new Scanner(file);

            System.out.println("File Content:");

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println(line);
            }

            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}
