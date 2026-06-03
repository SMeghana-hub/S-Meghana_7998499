//Task 3: Determine if a number entered by the user is even or odd.

import java.util.Scanner;

public class EvenOrOddChecker 
{

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) 
        {

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } 
        else {
            System.out.println(num + " is Odd");
        }

        sc.close();
        }
    }
}
