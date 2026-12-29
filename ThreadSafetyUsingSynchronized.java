package j.com.excersie.thread;

public class ThreadSafetyUsingSynchronized {

	static int count = 0;

	public static void increment() {

		synchronized (ThreadSafetyUsingSynchronized.class) {
			count++;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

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
		
		System.out.println(count);

	}

}
