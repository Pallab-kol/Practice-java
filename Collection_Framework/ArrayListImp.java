package Collection_Framework;

import java.util.*;
//import java.util.List;

public class ArrayListImp {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(90);
        System.out.println(l.add(100));

        System.out.println("Before remove original array: " + l);

        System.out.println("After removal via l.remove(): ");
        l.remove(0);
        System.out.println(l);

        ArrayList<Integer> a = new ArrayList<>();
        System.out.println("Adding elements using for loop: ");
        for (int i = 0; i < 5; i++) {
            a.add(i + 10);
        }
        System.out.println("size of a: " + a.size());
        Collections.shuffle(a);
        System.out.println(a);
        Collections.sort(a);
        System.out.println(a);
        System.out.println("Is 5 there?: " + a.contains(5));
        System.out.println("at 4th element of a: " + a.get(3));
    }
}
