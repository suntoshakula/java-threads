package j.com.excersie;

class Singleton{
	private static volatile Singleton instance;
	
	private Singleton() {
		
	}
	
	public static Singleton getInstance() {
		
		if(instance == null) {
			synchronized (Singleton.class) {
				
				if(instance == null) {
					return new Singleton();
				}				
			}
			
		}
		return instance;
	}
}

public class A01SingletonThreadsafe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Singleton obj = Singleton.getInstance();
		
		Singleton obj1 = Singleton.getInstance();
		
		System.out.println(obj == obj1);
		

	}

}
