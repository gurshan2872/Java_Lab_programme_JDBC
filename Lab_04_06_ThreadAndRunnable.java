// Task 1: Extending the Thread class
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " (extends Thread) -> Count: " + i);
        }
    }
}

// Task 2: Implementing the Runnable interface
class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " (implements Runnable) -> Count: " + i);
        }
    }
}

public class Lab_04_06_ThreadAndRunnable {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.setName("Worker-1");

        Thread t2 = new Thread(new MyRunnable());
        t2.setName("Worker-2");

        // Start both threads concurrently
        t1.start();
        t2.start();
    }
}
