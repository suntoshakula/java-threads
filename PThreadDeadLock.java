package j.com.excersie.thread;

import java.io.IOException;

public class PThreadDeadLock {

    public static void main(String[] args) throws IOException {

        Object x = new Object();
        Object x2 = new Object();

        Thread t1 = new Thread(() -> {

            synchronized (x) {

                System.out.println("t1: lock 1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                synchronized (x2) {

                    System.out.println("t1: lock 2");

                }

            }

        });

        Thread t2 = new Thread(() -> {
            synchronized (x2) {

                System.out.println("t2: lock 1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }


                synchronized (x) {

                    System.out.println("t2: lock2");

                }
            }


        });

        t1.start();
        t2.start();

    }

}

//A prime number is a number greater than 1 that has exactly two factors: 1 and itself.

//2, 3, 5, 7, 11, 13, 17...