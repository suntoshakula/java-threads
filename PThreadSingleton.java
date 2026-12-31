package j.com.excersie.thread;

class Singletonq {

	private static Singletonq instance;
	private static int x1;

	private Singletonq() {}

	public static synchronized Singletonq getInstance(int x) {

		if (instance == null) {
			instance = new Singletonq();
			x1 = x;
		}
		return instance;
	}

}

public class PThreadSingleton {

	public static void main(String[] args) {

		Singletonq obj1 = Singletonq.getInstance(3);
		Singletonq obj2 = Singletonq.getInstance(5);

		System.out.println(obj1==obj2);
		// System.out.println("obj1 "+obj1.x1); cannot access beaware

	}

}
