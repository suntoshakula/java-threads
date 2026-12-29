package j.com.excersie.thread;

public class PThreadRunnable {

	public static void main(String[] args) {
		
		Runnable r1 = () -> System.out.println("My Runnable");
		
		Thread t = new Thread(r1);
		t.start();
	}

}
