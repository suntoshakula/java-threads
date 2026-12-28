package j.com.excersie.thread;
class MyThreadx extends Thread {
    @Override
    public void run() {
        System.out.println("In run method; thread name is: " + Thread.currentThread().getName());
    }
}

class MyThreadx2 extends Thread {
    @Override
    public void run() {
        System.out.println("2 In run method; thread name is: " + Thread.currentThread().getName());
    }
}

public class ThreadMultipleStart {

    public static void main(String args[]) {
        Thread myThread = new MyThreadx();
        Thread myThread2 = new MyThreadx2();
        myThread.start(); // #1
        myThread2.start(); // #1
        System.out.println("In main method; thread name is: " + Thread.currentThread().getName());
    }
}