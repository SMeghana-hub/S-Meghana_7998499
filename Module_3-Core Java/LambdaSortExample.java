// Task 27 : Sort a list of strings using a lambda expression.
import java.util.*;

public class LambdaSortExample {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Ravi");
        names.add("Anjali");
        names.add("Kiran");
        names.add("Balu");
        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println("Sorted List:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}
