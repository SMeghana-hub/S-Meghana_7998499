//Task 38: Use a tool like JD-GUI or CFR to decompile a .class file.
public class SimpleProgram {

    public void showMessage() {

        System.out.println("Welcome to Java Decompilation");
    }

    public static void main(String[] args) {

        SimpleProgram obj = new SimpleProgram();

        obj.showMessage();
    }
}