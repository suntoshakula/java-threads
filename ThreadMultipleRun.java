package j.com.excersie.thread;
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("In run method; thread name is: " + Thread.currentThread().getName());
    }
}

class MyThread2 extends Thread {
    @Override
    public void run() {
        System.out.println("2 In run method; thread name is: " + Thread.currentThread().getName());
    }
}

public class ThreadMultipleRun {

    public static void main(String args[]) {
        Thread myThread = new MyThread();
        Thread myThread2 = new MyThread2();
        myThread.run(); // #1
        myThread2.run(); // #1
        System.out.println("In main method; thread name is: " + Thread.currentThread().getName());
    }
}