package Collection_Framework;
import java.util.LinkedList;


public class LinkedListCol {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(20);
        list.add(30);
        list.add(40);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " -> ");
        }
        System.out.println("null");
        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(50);
        list2.add(50);
        list2.add(70);
        list.addAll(list2);
        System.out.println("After merging list2 with list: " + list);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " -> ");
        }
        System.out.println("null");
        System.out.println("index of 150: " + list.indexOf(150));
        System.out.println("Index of 50(first occurence): " + list.indexOf(50));
        System.out.println("Index of 50(last occurence): " + list.lastIndexOf(50));
        list.remove(5);
        System.out.println("After removal of indiex 5: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " -> ");
        }
        System.out.println("null");
        //removing first element
        list.removeFirst();
        System.out.println(list);
    }
}
