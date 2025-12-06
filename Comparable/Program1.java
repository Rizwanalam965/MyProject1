package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program1 {
    public static void main(String [] args){
        List <Integer> l1 = new ArrayList<>();
        l1.add(30);
        l1.add(16);
        l1.add(20);
        l1.add(21);
        l1.add(22);
        System.out.println("Before sort "+ l1);
        Collections.sort(l1); // collections is  a class
        System.out.println("After Sorting "+l1);
    }


}
