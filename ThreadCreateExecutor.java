package j.com.excersie.thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadCreateExecutor {
    public static void main(String[] args) {
        
    		// Create a thread pool with a fixed number of threads
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable task = () -> System.out.println("Thread is running using ExecutorService" + Thread.currentThread().getName());

        // Submit the task to the thread pool
        executor.submit(task);
        executor.submit(task);
        executor.submit(task);
        executor.submit(task);

        
        // Shutdown the executor
        executor.shutdown();
        
    }
}
