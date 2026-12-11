public class Lab_07_09_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        // Thread 1: Uses sleep()
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("T1: Going to sleep for 1 second...");
                Thread.sleep(1000);
                System.out.println("T1: Woke up and finished!");
            } catch (InterruptedException e) {
                System.out.println("T1: Interrupted!");
            }
        });

        // Thread 2: Runs after T1 finishes using join()
        Thread t2 = new Thread(() -> {
            System.out.println("T2: Running after T1 completed.");
        });

        // Thread 3: Sleeps long, will be interrupted by main thread
        Thread t3 = new Thread(() -> {
            try {
                System.out.println("T3: Sleeping for 5 seconds...");
                Thread.sleep(5000);
                System.out.println("T3: Completed normally.");
            } catch (InterruptedException e) {
                System.out.println("T3: Was interrupted while sleeping!");
            }
        });

        t1.start();
        t1.join(); // Main thread waits until t1 finishes

        t2.start();
        t2.join(); // Main thread waits until t2 finishes

        t3.start();
        Thread.sleep(500); // Give t3 time to enter sleep
        System.out.println("Main: Interrupting T3 now...");
        t3.interrupt();
    }
}
