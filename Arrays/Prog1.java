package Arrays;
import java.util.*;

public class Prog1 {
    public static void main(String[] args) {
        int [] a = new int[] {12, 19, 37};
        System.out.println(a);
        System.out.println("Array length is :"+a.length);
        System.out.println(a[0]);
        System.out.println(a[1]);
        // System.out.println(a[3]);

            int [] b = {2,3,5,64,1,6};
            Arrays.sort(b);
            System.out.println(Arrays.toString(b));
            System.out.println("maximum number of array is :"+b[b.length-1]);
        
    }
}
