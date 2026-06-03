// Task 30: Determine the type of an object and respond accordingly
public class PatternSwitchExample {

    public static void checkObject(Object obj) {

        if (obj instanceof Integer) {
            System.out.println("Integer value: " + obj);
        } 
        else if (obj instanceof String) {
            System.out.println("String value: " + obj);
        } 
        else if (obj instanceof Double) {
            System.out.println("Double value: " + obj);
        } 
        else {
            System.out.println("Unknown type");
        }
    }

    public static void main(String[] args) {

        checkObject(100);
        checkObject("Hello Java");
        checkObject(10.5);
        checkObject(true);
    }
}