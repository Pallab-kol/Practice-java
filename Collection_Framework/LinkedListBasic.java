package Collection_Framework;

public class LinkedListBasic {
    //create new empty node
    public class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    private Node head;

    //adding elements at the starting of list
    public void AddFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void AddLast(int data){
        Node newNode = new Node(data);
        //corner case for empty list
        if(head == null){
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void RemoveFirst(){
        if(head == null) {
            System.out.println("List is empty!");
            return;
        }
        head = head.next;
    }

    public void RemoveLast(){
        //corner case if list is empty
        if(head == null){
            System.out.println("list is empty!");
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        //list iteration
        while (lastNode.next != null) {
            secondLast = secondLast.next;
            lastNode = lastNode.next;
        }
        secondLast.next = null;
    }

    public void SizeList(){
        int count = 0;
        Node curNode = head;
        while (curNode != null) {
            count++;
            curNode = curNode.next;
        }
        System.out.println(count);
    }

    public boolean search(int target){
        Node currNode = head;
        while (currNode != null) {
            if(currNode.data == target){
                //System.out.println("Key is found.");  //if using void as return type
                return true;
            }
            currNode = currNode.next;
        }
        //System.out.println("Key is not found.");
        return false;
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
        list.RemoveFirst();
        list.Display();
        list.RemoveLast();
        list.Display();
        list.SizeList();
        System.out.println(list.search(15));
    }
}
