package j.com.excersie.thread;


// create using extends thread
class ThreadCreateA extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        ThreadCreateA t = new ThreadCreateA();
        t.start();  // Starts the thread
    }
}
