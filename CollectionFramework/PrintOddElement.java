package CollectionFramework;

import java.util.ArrayList;

public class PrintOddElement {
    public static void main(String[] args) {
        //find evenNUmber and delete all the even number then it will give odd number
        ArrayList<Integer> a1 = new  ArrayList<>();
        a1.add(31); a1.add(23); a1.add(50); a1.add(30); a1.add(21);
        for(int i=0; i<a1.size(); i++){
            if(a1.get(i)%2==0)
            a1.remove(i--);

        }
        System.out.println(a1);
    }
}
