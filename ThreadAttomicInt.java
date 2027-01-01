package j.com.excersie.thread;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadAttomicInt {

    static AtomicInteger count = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        //Operations happen in ONE step (atomic), so no race condition”

        Thread t1 = new Thread(() -> {

            System.out.println("s " + Thread.currentThread().getName());
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            System.out.println("x " + Thread.currentThread().getName());
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });

        t1.start();
        t2.start();

        try {
            System.out.println("wlecx: main");
            t1.join();
            System.out.println("wlec: main");
            t2.join();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        System.out.println(count);

    }

}
