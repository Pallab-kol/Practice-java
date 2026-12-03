package Threading;

class SumArray2{
    private int sum;
    int sumArray(int [] nums){
        sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            System.out.println("Running total for " + Thread.currentThread().getName() + " is " + sum);
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e.getLocalizedMessage());
            }
        }
        return sum;
    }
}

class MyThread5 implements Runnable{
    Thread t;
    static SumArray2 s = new SumArray2();
    int [] a;
    int answer;
    //construct a new thread
    MyThread5(String name, int [] nums){
        t = new Thread(this, name);
         a = nums;
         t.start();
    }
    public void run(){
        System.out.println(t.getName() + " is running . . .");
        synchronized(s){
            answer = s.sumArray(a);
        }
        System.out.println("Sum for " + t.getName() + " is " + answer);
        System.out.println(t.getName() + " is terminating.");
    }
}

public class SynchroBlock {
    public static void main(String[] args) {
        int [] a = {1, 3, 5 ,7, 9};
        MyThread5 m1 = new MyThread5("Thread1", a);
        MyThread5 m2 = new MyThread5("Thread2", a);
        try {
            m1.t.join();
            m2.t.join();
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }
}
