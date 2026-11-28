package Threading;

class MyThread2 implements Runnable {

    // Volatile flag to stop the thread safely
    private volatile boolean exit;

    private String name;
    Thread t;

    MyThread2(String threadName) {
        name = threadName;
        t = new Thread(this, name);
        System.out.println("New thread: " + t);
        exit = false;

        // Start the thread
        t.start();
    }

    // Thread execution starts here
    public void run() {
        int i = 0;

        while (!exit) {
            System.out.println(name + ": " + i);
            i++;

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Caught: " + e);
            }
        }

        System.out.println(name + " Stopped.");
    }

    // Method to stop the thread
    public void stopThread() {
        exit = true;
    }
}

// Main class
public class StopThread {

    public static void main(String[] args) {

        // Create two threads
        MyThread2 t1 = new MyThread2("First Thread");
        MyThread2 t2 = new MyThread2("Second Thread");

        try {
            Thread.sleep(500);

            // Stop both threads
            t1.stopThread();
            t2.stopThread();

            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Caught: " + e);
        }

        System.out.println("Exiting the main thread");
    }
}
