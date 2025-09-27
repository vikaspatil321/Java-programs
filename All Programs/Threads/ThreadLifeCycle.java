public class ThreadLifeCycle extends Thread {
    public void run() {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        ThreadLifeCycle t = new ThreadLifeCycle();

        System.out.println("State after creation: " + t.getState()); // NEW
        t.start();
        System.out.println("State after start(): " + t.getState());  // RUNNABLE or RUNNING
    }
}
