package j.com.excersie.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadExecutor2 {

    static volatile boolean flag = true;

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            int orderId = i;

            executor.submit(() -> {
                System.out.println("Processing Order " + orderId + " by " + Thread.currentThread().getName());

                try {
                    Thread.sleep(1000); // simulate processing time
                } catch (Exception e) {
                }

                System.out.println("Completed Order " + orderId);
            });
        }

        executor.shutdown();

    }

}
