import java.util.concurrent.*;

public class Lab_25_27_CallableFutureScheduled {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // 1. Callable for Square of 5
        Callable<Integer> squareTask = () -> 5 * 5;

        // 2. Callable for Sum of 1 to 10
        Callable<Integer> sumTask = () -> {
            int sum = 0;
            for (int i = 1; i <= 10; i++) sum += i;
            return sum;
        };

        // 3. Callable for Factorial of 5
        Callable<Integer> factTask = () -> {
            int fact = 1;
            for (int i = 1; i <= 5; i++) fact *= i;
            return fact;
        };

        Future<Integer> f1 = executor.submit(squareTask);
        Future<Integer> f2 = executor.submit(sumTask);
        Future<Integer> f3 = executor.submit(factTask);

        System.out.println("Square of 5: " + f1.get());
        System.out.println("Sum (1 to 10): " + f2.get());
        System.out.println("Factorial of 5: " + f3.get());
        executor.shutdown();

        // 4. ScheduledExecutorService (runs after 2 seconds delay)
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        System.out.println("Scheduling delayed task for 2 seconds...");
        scheduler.schedule(() -> System.out.println("Delayed task executed!"), 2, TimeUnit.SECONDS);
        scheduler.shutdown();
    }
}
