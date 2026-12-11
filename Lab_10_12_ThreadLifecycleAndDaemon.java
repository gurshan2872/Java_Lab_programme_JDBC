public class Lab_10_12_ThreadLifecycleAndDaemon {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(500); // Moves to TIMED_WAITING
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // 1. NEW state (created, not started)
        System.out.println("State after creation: " + worker.getState());

        // Set priority (1 = MIN, 5 = NORM, 10 = MAX)
        worker.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Worker Priority: " + worker.getPriority());

        // 2. RUNNABLE state
        worker.start();
        System.out.println("State after start(): " + worker.getState());

        // 3. TIMED_WAITING state
        Thread.sleep(100);
        System.out.println("State during sleep(): " + worker.getState());

        // 4. TERMINATED state
        worker.join();
        System.out.println("State after completion: " + worker.getState());

        // 5. Daemon Thread demonstration
        Thread daemonThread = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread running in background...");
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
        });
        daemonThread.setDaemon(true); // Must be set before start()
        daemonThread.start();

        Thread.sleep(500);
        System.out.println("Main thread ending (JVM automatically stops Daemon thread).");
    }
}
