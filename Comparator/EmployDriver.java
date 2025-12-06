package Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployDriver {
    public static void main(String[] args) {
        
        List <Employ>  l1 = new ArrayList<> ();
        l1.add(new Employ("Mohan :",125,20000));
        l1.add(new Employ("Sohan :",122,10000));
        l1.add(new Employ("Aman  :",121,25000));
        l1.add(new Employ("Naman :",120,30000));

        System.out.println(" ====Before Sorting =====");
        for(Employ e:l1){
            System.out.println(e);
        }
        System.out.println(" ====After Sorting =====");
        Collections.sort(l1, new IDComparatorAscendingOrder());
        for(Employ e:l1){
            System.out.println(e);
        }
        System.out.println(" ====After DescendingOrder  Salary =====");
        Collections.sort(l1,new IDComparatorDescendingOrder());
        for(Employ e1:l1){
            System.out.println(e1);
        }


    }
}
