package j.com.excersie.thread;

public class ThreadNotifyAll {

    static volatile boolean flag = true;

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        Object lock = new Object();

        Runnable task = () -> {
            synchronized (lock) {
                try {
                    System.out.println(Thread.currentThread().getName() + " waiting...");
                    lock.wait();
                    System.out.println(Thread.currentThread().getName() + " resumed");
                } catch (Exception e) {
                }
            }
        };

        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");

        t1.start();
        t2.start();

        Thread.sleep(1000);

        synchronized (lock) {
            System.out.println("inmain " + Thread.currentThread().getName());
            System.out.println("Main notifying all...");
            lock.notifyAll();
        }

    }

}
