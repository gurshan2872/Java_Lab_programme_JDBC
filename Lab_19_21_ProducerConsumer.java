import java.util.LinkedList;

class BoundedBuffer {
    private LinkedList<Integer> list = new LinkedList<>();
    private final int CAPACITY = 2;

    public synchronized void produce(int item) throws InterruptedException {
        while (list.size() == CAPACITY) {
            System.out.println("Buffer FULL. Producer waiting...");
            wait();
        }
        list.add(item);
        System.out.println("Produced: " + item + " | Buffer: " + list);
        notifyAll(); // Wake up consumer
    }

    public synchronized void consume() throws InterruptedException {
        while (list.isEmpty()) {
            System.out.println("Buffer EMPTY. Consumer waiting...");
            wait();
        }
        int item = list.removeFirst();
        System.out.println("Consumed: " + item + " | Buffer: " + list);
        notifyAll(); // Wake up producer
    }
}

public class Lab_19_21_ProducerConsumer {
    public static void main(String[] args) {
        BoundedBuffer buffer = new BoundedBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 4; i++) {
                    buffer.produce(i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 4; i++) {
                    buffer.consume();
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {}
        });

        producer.start();
        consumer.start();
    }
}
