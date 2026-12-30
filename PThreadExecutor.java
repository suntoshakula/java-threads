package j.com.excersie.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PThreadExecutor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExecutorService executor = Executors.newFixedThreadPool(3);

		Runnable task1 = new Runnable() {
			public void run() {
				System.out.println("task 1");
			}
		};

		Runnable task2 = new Runnable() {
			public void run() {
				System.out.println("task 2");
			}
		};

		Runnable task3 = new Runnable() {
			public void run() {
				System.out.println("task 3");
			}
		};
		
		
		executor.submit(task1);
		executor.submit(task2);
		executor.submit(task3);

	}

}

/*

ExecutorService
↓
3 worker threads
↓
Task 1 ──┐
Task 2 ──┼── run concurrently
Task 3 ──┘

*/