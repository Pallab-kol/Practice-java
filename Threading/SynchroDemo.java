package Threading;

class SumArray1{    
    private int sum;
    synchronized int sumArray(int [] nums){     //shared resource for the threads
        sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            System.out.println("Running total for " + Thread.currentThread().getName() + " is " + sum);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e.getLocalizedMessage());
            }
        }
        return sum;
    }
}

class MyThread4 implements Runnable{
    Thread t;
    static SumArray1 s = new SumArray1();
    int [] a;
    int answer;
    MyThread4(String name, int [] nums){
        t = new Thread(this, name);
        a = nums;
        t.start();
    }

    public void run(){
        //int sum;
        System.out.println(t.getName() + " starting.");
        answer = s.sumArray(a);
        System.out.println("Sum for " + t.getName() + " is " + answer);
        System.out.println(t.getName() + " is terminating.");
    }
}

public class SynchroDemo {
    public static void main(String[] args) {
        int [] a = {1, 2, 3 , 4 , 5};
        MyThread4 m1 = new MyThread4("Thread1", a);
        MyThread4 m2 = new MyThread4("Thread2", a);

        try {
            m1.t.join(500);
            m2.t.join(500);
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }
}
