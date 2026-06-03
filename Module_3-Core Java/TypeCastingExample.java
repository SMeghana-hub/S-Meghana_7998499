// Task 7: Convert a double to an int and vice versa.

public class TypeCastingExample {

    public static void main(String[] args) {

        // double value
        double a = 10.75;

        // converting double to int (manual casting)
        int b = (int) a;

        System.out.println("Double value: " + a);
        System.out.println("After converting to int: " + b);

        // integer value
        int x = 20;

        // converting int to double (automatic casting)
        double y = x;

        System.out.println("\nInt value: " + x);
        System.out.println("After converting to double: " + y);
    }
}
