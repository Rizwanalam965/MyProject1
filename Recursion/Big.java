package Recursion;

import java.util.Scanner;

public class Big {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first num");
        int a = sc.nextInt();
        int big = a;
        char c;
        do{
            System.out.println("Enter the second num");
            int b= sc.nextInt();
            big = big(big, b);
            System.out.println("Press Y/y to enter the next Number");
            c = sc.next().charAt(0);
        }while(c=='Y'|| c=='y');
        System.out.println("the Bigest Number is"+big);
    }
    public static int big(int a,int b){
        return a>b?a:b;
    }
}
