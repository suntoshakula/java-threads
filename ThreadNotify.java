package j.com.excersie.thread;

public class ThreadNotify {
	
	static volatile boolean flag = true;


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Object lock = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("T1 waiting...");
                    lock.wait();
                    System.out.println("T1 resumed");
                } catch (Exception e) {}
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("T2 notifying...");
                lock.notify();
            }
        });

        t1.start();
        Thread.sleep(1000);
        t2.start();

	}

}
