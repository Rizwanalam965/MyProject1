package Recursion;

import java.util.Scanner;

public class CountDigit {
    static int Count=0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        getCount(n);
        System.out.println("Total digit n is "+ Count);
    }
    public static void getCount(int n){
        if(n>0){
            Count++;
            getCount(n/10);
        }
    }
    
}
