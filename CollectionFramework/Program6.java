package CollectionFramework;

import java.util.ArrayList;
import java.util.Collection;

public class Program6 {
    public static void main(String[] args) {
        Collection <Integer> c1 = new ArrayList<>();
        c1.add(23);
        c1.add(45);
        c1.add(41);
        c1.add(56);
        for(Object x: c1){
            System.out.print(x +" ");
        }
    }
}
