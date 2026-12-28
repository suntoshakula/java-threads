package j.com.excersie.thread;
class ThreadCreateRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread is running using Runnable");
    }

    public static void main(String[] args) {
        ThreadCreateRunnable task = new ThreadCreateRunnable();
        Thread t = new Thread(task);  // Passing Runnable to the Thread
        t.start();  // Starts the thread
    }
}
