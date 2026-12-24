package Collection_Framework;
import java.util.*;
public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(14);
        arr.add(54);
        arr.add(-8);
        arr.add(12);
        arr.add(29);

        //Iterator variable creation:
        Iterator<Integer> it = arr.iterator();

        //using hasNext() method to test if there is any element available to iterate:
        System.out.print("Original ArrayList: ");
        while (it.hasNext()) {
            
            System.out.print("| " + it.next() + " |");  //using it.next() to find the elements then print them
        }
        System.out.println();

        //deletion operation using iterator:
        ListIterator<Integer> li = arr.listIterator();
        while (li.hasNext()) {
            if (li.next().equals(12)) {
                li.remove();
            }
        }

        //after deletion printing:
        li = arr.listIterator();
        System.out.print("After deletion ArrayList: ");
        while (li.hasNext()) {
            System.out.print("| " + li.next() + " |");
        }
        System.out.println();

        //addition of element after deletion:
        li = arr.listIterator();
        while (li.hasNext()) {
            if (li.next().equals(14)) {
                li.add(23);
            }
        }

        //after addition printing:
        li = arr.listIterator();
        System.out.print("After addition ArrayList: ");
        while (li.hasNext()) {
            System.out.print("| " + li.next() + " |");
        }
        System.out.println();

        //updating list:
        li = arr.listIterator();
        Integer curInteger; 
        while (li.hasNext()) {
            curInteger = li.next();
            if (curInteger.equals(54)) {
                li.set(28);
            } else if (curInteger.equals(-8)) {
                li.set(8);
            } else if (curInteger.equals(29)) {
                li.set(0);
            }
        }

        //printing updates list:
        System.out.print("After changes ArrayList: ");
        li = arr.listIterator();
        while (li.hasNext()) {
            System.out.print("| " + li.next() + " |");
        }
    }
}
