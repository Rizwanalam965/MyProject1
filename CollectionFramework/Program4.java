package CollectionFramework;

import java.util.ArrayList;
import java.util.Collection;

public class Program4 {
    public static void main(String[] args) {
        Collection c1 = new ArrayList<>();
        c1.add(23);
        c1.add(34);
        c1.add(40);
        System.out.println(c1);
        Collection c2 = new ArrayList<>();
        c2.add(60);
        c2.add(70);
        c2.add(80);

        System.out.println("c1 HashCode is :"+c1.hashCode());

        System.out.println("c2 HashCode is :"+c2.hashCode());

        System.out.println("c1 is :"+ c1);

        System.out.println("c2 is :"+c2);

        // System.out.println(c1.add(c2)); 
        //  it act as a c2 is one element but downside;
        c1.addAll(c2);
        System.out.println("now c1 is "+c1);
        System.out.println(c1.contains(80)); //true
        System.out.println(c1.contains(100));
    }
}
