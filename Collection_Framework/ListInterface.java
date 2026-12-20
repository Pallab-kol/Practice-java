package Collection_Framework;
import java.util.*;
public class ListInterface {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(5);
        l.add(5);
        l.add(3);
        l.add(6);
        l.add(10);
        l.add(10);
        System.out.println(l);
        //finding index of element
        System.out.println(l.lastIndexOf(10));      //print the first occurence of the given element from the last
        System.out.println(l.indexOf(5));       //print the first occurence of the given element
        
    }
}
