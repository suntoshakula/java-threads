package j.com.excersie.thread;

class Singleton{
	private static volatile Singleton instance;
	
	private Singleton() {
		
	}
	
	public static Singleton getInstance() {
		
		if(instance == null) {
			synchronized (Singleton.class) {
				
				if(instance == null) {
					instance =  new Singleton(); //accessing private variable
				}				
			}
			
		}
		return instance;
	}
}

// Double-checked locking singleton

public class A01SingletonThreadsafe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Singleton obj = Singleton.getInstance();
		
		Singleton obj1 = Singleton.getInstance();
		
		System.out.println(obj == obj1);
		System.out.println(obj.equals(obj1));
		

	}

}
