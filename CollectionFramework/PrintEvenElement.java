package CollectionFramework;

import java.util.ArrayList;

public class PrintEvenElement {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new  ArrayList<>();
        a1.add(31); a1.add(23); a1.add(50); a1.add(30); a1.add(21);
        for(int i=0; i<a1.size(); i++){
            if(a1.get(i)%2==1)
            a1.remove(i--);

        }
        System.out.println(a1);
    }
}
