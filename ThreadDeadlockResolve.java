package j.com.excersie.thread;

public class ThreadDeadlockResolve {

    public static void main(String[] args) {

        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {
                System.out.println("T1 locked lock1");

                sleep(100);

                synchronized (lock2) {
                    System.out.println("T1 locked lock2");
                    System.out.println("T1 working...");
                    sleep(100);
                }
            }

            System.out.println("T1 released both locks");

        });

        Thread t2 = new Thread(() -> {

            synchronized (lock1) {  // Same order as T1
                System.out.println("T2 locked lock1");

                sleep(100);

                synchronized (lock2) {
                    System.out.println("T2 locked lock2");
                    System.out.println("T2 working...");
                    sleep(100);
                }
            }

            System.out.println("T2 released both locks");

        });

        t1.start();
        t2.start();
    }

    static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}