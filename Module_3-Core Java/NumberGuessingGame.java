//Task 10: Create a game where the user guesses a randomly generated number.

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // generating random number between 1 and 100
        int number = rand.nextInt(100) + 1;

        int guess = 0;

        System.out.println("Guess the number between 1 and 100");

        while (guess != number) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > number) {
                System.out.println("Too high! Try again.");
            } 
            else if (guess < number) {
                System.out.println("Too low! Try again.");
            } 
            else {
                System.out.println("Correct! You guessed it.");
            }
        }

        sc.close();
    }
}
