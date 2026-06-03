//Task 40: Launch 100,000 virtual threads that each print a message.
public class VirtualThreadDemo {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();

        // create 100000 virtual threads
        for (int i = 1; i <= 100000; i++) {

            int number = i;

            Thread.startVirtualThread(() -> {

                System.out.println(
                    "Virtual Thread: " + number
                );
            });
        }

        long endTime = System.currentTimeMillis();

        System.out.println(
            "Time Taken: " +
            (endTime - startTime) +
            " ms"
        );
    }
}