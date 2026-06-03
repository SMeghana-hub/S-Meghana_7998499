// Task 18: Create a base class Animal and a subclass Dog.

class Animal {

    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}


class Dog extends Animal {

    // overriding parent method
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

public class InheritanceDemo {

    public static void main(String[] args) {

        // parent class object
        Animal a = new Animal();
        a.makeSound();

        // child class object
        Dog d = new Dog();
        d.makeSound();
    }
}
