// Create a class that extends Thread

class MyThread extends Thread {
    public void run() {
        // This code will run in the thread
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Count: " + i);
            try {
                Thread.sleep(500); // Sleep for 500ms
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        // Create two threads
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        // Name the threads
        t1.setName("Thread-A");
        t2.setName("Thread-B");

        // Start both threads
        t1.start();
        t2.start();
    }
}
