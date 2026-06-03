//Task 41: Execute multiple Callable tasks that return results.
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorCallableDemo {

    public static void main(String[] args) {

        try {

            // create thread pool
            ExecutorService executor =
                Executors.newFixedThreadPool(3);

            // callable task 1
            Callable<String> task1 = () -> {

                return "Task 1 completed";
            };

            // callable task 2
            Callable<String> task2 = () -> {

                return "Task 2 completed";
            };

            // callable task 3
            Callable<String> task3 = () -> {

                return "Task 3 completed";
            };

            // submit tasks
            Future<String> result1 = executor.submit(task1);

            Future<String> result2 = executor.submit(task2);

            Future<String> result3 = executor.submit(task3);

            // get results
            System.out.println(result1.get());

            System.out.println(result2.get());

            System.out.println(result3.get());

            // shutdown executor
            executor.shutdown();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}