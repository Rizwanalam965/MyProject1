package Fibonacci;

import java.util.Scanner;

public class NthTermRec {
    public static void main(String[] args) {
        System.out.println("Enter your Nth term Number");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int result =fib(n);
        System.out.println(n + "th  term of Fibonacci is :"+ result);
    }
    public static int fib(int n){
        if(n==1){
            return 0;
        }
        else if (n==2){
            return 1;
        }
        else{
            return  fib(n-2)+fib(n-1);
        }
    }
}
