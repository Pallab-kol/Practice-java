package Collection_Framework;
import java.util.HashSet;
import java.util.Iterator;
public class HashSetCol {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);
        set.add(1);

        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.hasNext() + " ");
            System.out.println(it.next());
        }
    }
}
