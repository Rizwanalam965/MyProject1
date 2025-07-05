package CollectionFramework;

import java.util.ArrayList;
import java.util.Collection;

public class Program2 {
    public static void main(String[] args) {
        Collection c1 = new ArrayList<>() ;
            c1.add(23);
            c1.add(34);
            c1.add(45.4);
            System.out.println("c1 is now :"+ c1);
            c1.add("abc");
            c1.add('@');
            c1.add(60);
            System.out.println("c1  is now :"+c1);
            c1.remove(23);
            c1.remove(100);
            System.out.println("now c1 is :"+c1);
            
        
    }
}
