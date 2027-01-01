package j.com.excersie.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadExecutor {

    static volatile boolean flag = true;

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            int task = i;
            executor.submit(() -> {
                System.out.println("Task " + task + " handled by " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();

    }

}
