package Collection_Framework;

public class LinkedListBasic {
    public class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    private Node head;

    public void AddFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void AddLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void Display(){
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        LinkedListBasic list = new LinkedListBasic();
        list.AddFirst(10);
        list.AddFirst(20);
        list.AddFirst(30);
        list.AddLast(0);
        list.Display();
    }
}
