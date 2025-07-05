package CollectionFramework;

import java.util.Collection;
import java.util.ArrayList;

public class Program5 {
    public static void main(String[] args) {
        Collection c1 = new ArrayList<>();
        c1.add(23);
        c1.add(45);
        c1.add(41);
        c1.add(56);
        for(Object x: c1){
            System.out.print(x +" ");
        }
    }
}
