package j.com.excersie.thread;

public class ThreadJoin {
	
	static volatile boolean flag = true;


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("T1: " + i);
            }
            System.out.println("t1 finished");
        });

        t1.start();
        System.out.println("exe..");
        t1.join(); // main thread waits here

        System.out.println("Main thread finished");
	}

}
