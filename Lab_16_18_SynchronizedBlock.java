class SharedPrinter {
    private final Object lock = new Object();

    // Task 1: Uses synchronized block (only locks the critical section)
    public void printWithBlock(String msg) {
        System.out.println(Thread.currentThread().getName() + " preparing message (non-critical)...");
        
        // Critical section protected by synchronized block
        synchronized (lock) {
            System.out.print("[");
            try { Thread.sleep(200); } catch (InterruptedException e) {}
            System.out.println(msg + "]");
        }
    }

    // Task 2: Entire method is synchronized (locks whole method)
    public synchronized void printWithMethod(String msg) {
        System.out.println(Thread.currentThread().getName() + " inside synchronized method: " + msg);
    }
}

public class Lab_16_18_SynchronizedBlock {
    public static void main(String[] args) {
        SharedPrinter printer = new SharedPrinter();

        Thread t1 = new Thread(() -> printer.printWithBlock("Hello"), "Thread-A");
        Thread t2 = new Thread(() -> printer.printWithBlock("World"), "Thread-B");

        t1.start();
        t2.start();
    }
}
