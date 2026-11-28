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
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread: " + t.getName() + " is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Experiment {
    public static void main(String[] args) {
        ExThread e1 = new ExThread("1");
        ExThread e2 = new ExThread("2");
        ExThread e3 = new ExThread("3");
    }
}
