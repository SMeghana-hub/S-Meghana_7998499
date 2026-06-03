// Task 29: Create a record to represent a Person with name and age.

import java.util.*;
import java.util.stream.Collectors;

record Person(String name, int age) {}

public class RecordExample {

    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("Ravi", 22),
                new Person("Anjali", 17),
                new Person("Kiran", 25),
                new Person("Balu", 15)
        );

        System.out.println("All Persons:");
        people.forEach(System.out::println);

        List<Person> adults = people.stream()
                .filter(p -> p.age() >= 18)
                .collect(Collectors.toList());

        System.out.println("\nAdults (age >= 18):");
        adults.forEach(System.out::println);
    }
}
