package Recursion;

import java.util.Scanner;

public class getSum {
    static int sum=0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        getSum(n);
    }
    public static void getSum(int n){
        if(n>0){
            int sum=sum+n;
            getSum(n-1);
        }
        else
        System.out.println("Sum is ="+sum);


    }

}
