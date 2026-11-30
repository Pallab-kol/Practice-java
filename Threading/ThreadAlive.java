package Threading;

class Example1 implements Runnable{
    Thread thrd;
    Example1(String name){
        thrd = new Thread(this, name);
        thrd.start();
    }
    public void run(){
        System.out.println(thrd.getName() + " is starting...");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(400);
                System.out.println(thrd.getName() + " is running..." + " on count: " + i);
            }
        } catch (Exception e) {
            System.out.println("Exception caught:" + e.getMessage());
        }
        System.out.println(thrd.getName() + " is terminated.");
    }
        
}


public class ThreadAlive {
    public static void main(String[] args) {
        System.out.println("Main thread is running...");
        Example1 e1 = new Example1("Thread1");
        Example1 e2 = new Example1("Thread2");
        Example1 e3 = new Example1("Thread3");
        do {
            System.out.print(".");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Exception caught.");
            }
        } while (e1.thrd.isAlive() || e2.thrd.isAlive() || e3.thrd.isAlive());
        System.out.println("Main thread is ending.");
    }
}
