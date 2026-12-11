class Counter {
    int count = 0;

    // Without synchronization (causes race condition)
    public void incrementUnsafe() {
        count++;
    }

    // With synchronization (thread-safe)
    public synchronized void incrementSafe() {
        count++;
    }
}

public class Lab_13_15_RaceConditionAndSync {
    public static void main(String[] args) throws InterruptedException {
        // Part 1: Without synchronization
        Counter unsafeCounter = new Counter();
        Thread t1 = new Thread(() -> { for (int i = 0; i < 10000; i++) unsafeCounter.incrementUnsafe(); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 10000; i++) unsafeCounter.incrementUnsafe(); });
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("Expected: 20000 | Actual (Unsynchronized): " + unsafeCounter.count);

        // Part 2: With synchronization
        Counter safeCounter = new Counter();
        Thread t3 = new Thread(() -> { for (int i = 0; i < 10000; i++) safeCounter.incrementSafe(); });
        Thread t4 = new Thread(() -> { for (int i = 0; i < 10000; i++) safeCounter.incrementSafe(); });
        t3.start(); t4.start();
        t3.join(); t4.join();
        System.out.println("Expected: 20000 | Actual (Synchronized):   " + safeCounter.count);
    }
}
