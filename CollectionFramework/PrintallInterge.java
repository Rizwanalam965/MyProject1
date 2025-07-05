package CollectionFramework;

import java.util.ArrayList;

public class PrintallInterge {
    public static void main(String[] args) {
        ArrayList<Integer>  a1 = new ArrayList<>();
        a1.add(23); a1.add(34); a1.add(40); a1.add(50);
        a1.add(60);
        for(int i=0; i<a1.size(); i++)
        
            if(a1.get(i)%1==0)
            System.out.println(a1);
    }
}
