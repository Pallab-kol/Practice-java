package Threading;

class ThreadDemo implements Runnable{
    Thread t;
    public ThreadDemo(String name){
        t = new Thread(this, name);
        //Thread.currentThread().setPriority(7);
        t.start();
    }
    public synchronized void run(){
        System.out.println(t.getName() + " is starting . . .");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(0);
                System.out.println(t.getName() + " is running... with count of: " + i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(t.getName() + " is terminated...");
    }
}

public class ThreadJoin {
    public static void main(String[] args) {
        System.out.println("Main thread is running. . .");
        ThreadDemo e1 = new ThreadDemo("Thread1");
        ThreadDemo e2 = new ThreadDemo("Thread2");
        ThreadDemo e3 = new ThreadDemo("Thread3");
        //System.out.println(e1.t.getPriority());
            try {
                e1.t.join();
                System.out.println(e1.t.getName() + " joined.");
                e2.t.join();
                System.out.println(e2.t.getName() + " joined.");
                e3.t.join();
                System.out.println(e3.t.getName() + " joined.");
            } catch (Exception e) {
                System.out.println(e.getLocalizedMessage());
            }
            System.out.println("Main thread is terminating. . .");
        }
    }
