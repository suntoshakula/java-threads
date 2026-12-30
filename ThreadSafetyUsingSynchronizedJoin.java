package j.com.excersie.thread;

public class ThreadSafetyUsingSynchronizedJoin {

    static int count = 0;

    public static void increment() {
        synchronized (ThreadSafetyUsingSynchronized.class) {
            count++;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                increment();
        });

        t1.start();
        t2.start();

        // Main thread waits for both threads
        t1.join();
        t2.join();

        System.out.println("Final Count: " + count);
    }
}