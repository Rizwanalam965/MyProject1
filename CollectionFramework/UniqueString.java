package CollectionFramework;

import java.util.LinkedHashSet;
import java.util.Set;

public class UniqueString {
    public static void main(String[] args) {
        String  [] s = {"a","b","c","d","a","b"};
        Set <String> str = new LinkedHashSet<>();
        for(String x:s){
            str.add(x);

        }
        System.out.println(str);
    }
}
