package CollectionFramework;

import java.util.Collection;
import java.util.ArrayList;

public class Program3 {
    public static void main(String[] args) {
        Collection<Integer> c1 = new ArrayList<> ();
        c1.add(23);
        c1.add(45);
        // c1.add(45.5);
        // c1.add("abc");
        c1.add(60);
        System.out.println(c1.add(23));
        System.out.println(c1);

    }
}
