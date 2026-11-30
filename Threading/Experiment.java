package Threading;

class ExThread implements Runnable{
    Thread t;
    //private String name;
    ExThread(String name){
        //this.name = name;
        t = new Thread(this, name);
        t.start();
    }
    public void run(){
        System.out.println(t.getName() + " is starting...");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(400);
                System.out.println(t.getName() + " is running... with count: " + i);
            }
        } catch (Exception e) {
            System.out.println("Exception caught..." + e.getMessage());
        }
        System.out.println(t.getName() + " is terminating.");
    }  
}

public class Experiment {
    public static void main(String[] args) {
        System.out.println("Main thread is running...");
        ExThread e1 = new ExThread("Thread 1");
        ExThread e2 = new ExThread("Thread 2");
        ExThread e3 = new ExThread("Thread 3");
        for (int i = 0; i < 10; i++) {
            try {
                System.out.print(".");
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(("Exception caught..."));
            }
        }
        System.out.println(("Session terminated..."));
    }
}
