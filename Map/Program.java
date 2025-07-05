package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Program {
    public static void main(String[] args) {
        Map  m1 = new LinkedHashMap<>();
        m1.put(12, "xyz");
        m1.put("abc", 20);
        m1.put(18, 16);
        m1.put(12.5, 34);
        System.out.println(m1);

        Map<Integer,String> m2 = new LinkedHashMap<>();
        m2.put(18,"Mona");
        m2.put(20, "Ram");
        System.out.println(m2);


    }
}
