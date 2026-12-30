package j.com.excersie.thread;

public class ThreadRunnableRun {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Runnable r1 = new Runnable() {
			
			int count =0;
			
			@Override
			public void run() {
				
				for(int i =0;i<1000;i++) {
					
					count++;
					
				}
				
				System.out.println(count);
			}
		};
		
		Thread t = new Thread(r1);
		
		t.start();
		

	}

}


/*


Thread t1 = new Thread(() -> {

for (int i = 0; i < 1000; i++)
	increment();

});


*/