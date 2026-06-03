// Task 21: Define a custom exception InvalidAgeException.

import java.util.Scanner;
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above!");
            } else {
                System.out.println("Access granted. You are eligible.");
            }
        } 
        catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}