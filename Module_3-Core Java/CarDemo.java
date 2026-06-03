//Task 17: Create a Car class with attributes and methods.

class Car {

    String make;
    String model;
    int year;

    // method to display details
    void displayDetails() {
        System.out.println("Car Make: " + make);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year: " + year);
        System.out.println("----------------------");
    }
}

public class CarDemo {

    public static void main(String[] args) {

        Car car1 = new Car();
        car1.make = "Toyota";
        car1.model = "Innova";
        car1.year = 2020;

        Car car2 = new Car();
        car2.make = "Honda";
        car2.model = "City";
        car2.year = 2022;

        car1.displayDetails();
        car2.displayDetails();
    }
}

// to run
// javac CarDemo.java
// java CarDemo