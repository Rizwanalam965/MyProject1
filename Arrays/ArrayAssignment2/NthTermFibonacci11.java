package Arrays.ArrayAssignment2;

import java.util.Scanner;

public class NthTermFibonacci11 {
    public static void main(String[] args) {
        System.out.println("Enter your size");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int result =isFibo(n);
        System.out.println(n +"th Term of "+ result);
    }
    public static int isFibo(int n){
        int i=1,n1=0,n2=1,n3=0;
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        while (i<=n-2) {
            n3=n1+n2;
            n1=n2;
            n2=n3;
        }
        return n3;

    }
}
