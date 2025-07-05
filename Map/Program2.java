package Map;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Set;

public class Program2 {
    // ! Run loop on Map
    public static void main(String[] args) {
        Map<Integer, Integer> m1 = new LinkedHashMap<>();
        m1.put(15, 3);
        m1.put(20, 4);
        m1.put(45, 9);
        m1.put(50, 5);
        Set<Integer > Keys = m1.keySet();
        for(int k : Keys){
            System.out.println(k + " is :"+ m1.get(k)+ " times");
        }
    }
}
