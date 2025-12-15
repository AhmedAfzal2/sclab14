public class Task2 {
    public static void task2() {
        Counter sharedCounter = new Counter();

        Thread t1 = new CounterThread(sharedCounter);
        Thread t2 = new CounterThread(sharedCounter);
        Thread t3 = new CounterThread(sharedCounter);

        t1.start();
        t2.start();
        t3.start();

        try {
            // Wait for all threads to finish
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value: " + sharedCounter.getCount());
    }
}

class Counter {
    private int count = 0;

    // synchronized method
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterThread extends Thread {
    private final Counter counter;

    public CounterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
    }
}