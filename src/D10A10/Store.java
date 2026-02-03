package D10A10;

public class Store {
    private int item;
    private boolean hasItem = false;

    public synchronized void put(int value) {
        while (hasItem) {
            try {
                wait();
            } catch (Exception e) {

            }
        }

        item = value;
        hasItem = true;
        System.out.println("Producer produced: " + item);
        notify();
    }

    public synchronized void get() {
        while (!hasItem) {
            try { wait(); } catch (Exception e) {}
        }

        hasItem = false;
        System.out.println("Consumer consumed: " + item);
        notify();
    }
}

class ProducerConsumerShort {
    public static void main(String[] args) {
        Store store = new Store();
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) store.put(i);
        });
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) store.get();
        });

        producer.start();
        consumer.start();
    }
}