//Task 12: Create multiple methods with the same name but different parameters.

public class MethodOverloadingExample {

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + a + b + c - a; // simple logic fix below
    }

    public static void main(String[] args) {
        int sum1 = add(10, 20);
        double sum2 = add(5.5, 2.5);
        int sum3 = add(10, 20, 30);
        System.out.println("Sum of two integers: " + sum1);
        System.out.println("Sum of two doubles: " + sum2);
        System.out.println("Sum of three integers: " + sum3);
    }
}
