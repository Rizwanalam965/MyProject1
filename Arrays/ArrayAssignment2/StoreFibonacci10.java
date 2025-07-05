package Arrays.ArrayAssignment2;

import java.util.Scanner;

public class StoreFibonacci10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your size :");
        int nth=sc.nextInt();
        int [] a = StoreFibNumber(nth);
        for(int y :a){
            System.out.print(y +" ");
            break;
        }
        sc.close();
    }
    public static int []  StoreFibNumber(int nth){
        int [] a = new int[nth];
        int index=0;
            int  f= isFib(nth);
            a[index]=f;
        return a;
    }
    public static int isFib(int i){
        if(i<=0)
        return 0;
        if(i==1)
        return 1;
        int n1=0,n2=1, n3=0,p=0;
        while (p<=i-2) {
            n3= n1+n2;
            n1=n2;
            n2=n3;
            p++;
        }
        return n3;
    }
}
