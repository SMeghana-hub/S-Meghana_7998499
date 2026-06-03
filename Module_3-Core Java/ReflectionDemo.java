//Task 39: Load a class and invoke methods dynamically.
import java.lang.reflect.Method;

class Student {

    public void display() {

        System.out.println("Hello from display method");
    }

    public void showName(String name) {

        System.out.println("Student Name: " + name);
    }
}

public class ReflectionDemo {

    public static void main(String[] args) {

        try {

            // load class dynamically
            Class<?> cls = Class.forName("Student");

            System.out.println("Class Name: " + cls.getName());

            // get all methods
            Method[] methods = cls.getDeclaredMethods();

            System.out.println("\nMethods in class:");

            for (Method method : methods) {

                System.out.println("Method Name: " + method.getName());

                // print parameter count
                System.out.println(
                    "Parameter Count: " +
                    method.getParameterCount()
                );
            }

            // create object dynamically
            Object obj = cls.getDeclaredConstructor().newInstance();

            // invoke display() method
            Method displayMethod = cls.getMethod("display");

            displayMethod.invoke(obj);

            // invoke showName(String)
            Method showMethod =
                cls.getMethod("showName", String.class);

            showMethod.invoke(obj, "Meghana");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}