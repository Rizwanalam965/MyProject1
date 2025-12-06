package Comparator;

import java.util.Comparator;

public class IDComparatorDescendingOrder implements Comparator<Employ> {
    public int compare(Employ e1,Employ e2){
        return e2.id-e1.id;
    }
    
}
