package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program2 {
    
    public static void main(String [] args){
        List <String> l1 = new ArrayList<>();
        l1.add("Mohan");
        l1.add("Sohan");
        l1.add("Ram");
        l1.add("Shayam");
        l1.add("Kunal");
        System.out.println("Before sort "+ l1);
        Collections.sort(l1); // collections is  a class
        System.out.println("After Sorting "+l1);
    }
}
