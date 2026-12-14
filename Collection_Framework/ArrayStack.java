package Collection_Framework;

public class ArrayStack{
    private int [] arr;
    private int top;
    private int capacity;
    public ArrayStack(int size){
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    public void Push(int x){
        if(top == capacity - 1){
            System.out.println("Stack overflowed.");
            return;
        }
        arr[++top] = x;
    }

    public int Pop(){
        if(isEmpty()){
            System.out.println("Stack underflowed.");
            return -1;
        }
        return arr[top--];
    }

    public int Peek(){
        if(isEmpty()){
            System.out.println("Stack is empty.");
            return -1;
        }
        return arr[top];
    }

    public boolean isEmpty(){
        return top == -1;
    }
    public static void main(String[] args) {
        ArrayStack a = new ArrayStack(3);
        a.Push(12);
        a.Push(15);
        a.Push(67);
        //a.Push(56);

        System.out.println("Top element: " + a.Peek());
        System.out.println("Popped: " + a.Pop());
        System.out.println("New top element: " + a.Peek());
        //System.out.println("Popped: " + a.Pop());
        //System.out.println("Popped: " + a.Pop());
        //System.out.println("Popped: " + a.Pop());
    }
}
