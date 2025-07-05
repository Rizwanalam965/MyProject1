package CollectionFramework;

import java.util.ArrayList;
import java.util.Collection;

public class IterateCollection {
    public static void main(String[] args) {
        Collection <Integer> c1 = new ArrayList<>();
        c1.add(23); c1.add(33); c1.add(66); c1.add(80);
        for(int x:c1)
        System.out.println(c1);
    }
    

}
