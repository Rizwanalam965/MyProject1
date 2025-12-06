package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class UniqueArray {
    public static void main(String[] args) {
        int [] a = {2,3,4,5,6,2,3,8,9};
        Set <Integer> s = new HashSet<>();
        for( int x:a){
            s.add(x);
        }
        System.out.println(s);
    }
}
