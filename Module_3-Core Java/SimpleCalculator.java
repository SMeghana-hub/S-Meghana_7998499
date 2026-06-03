//Task2: Develop a calculator that performs addition, subtraction, multiplication, and division.

import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();

            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            System.out.print("Enter operation (+, -, *, /): ");
            char op = sc.next().charAt(0);

            double result = 0;

            if (op == '+') {
                result = a + b;
            } 
            else if (op == '-') {
                result = a - b;
            } 
            else if (op == '*') {
                result = a * b;
            } 
            else if (op == '/') {
                result = a / b;
            } 
            else {
                System.out.println("Invalid operation");
                return;
            }

            System.out.println("Result: " + result);
        }
    }
}