package BitwiseOperator.BitwiseAssignment;

import java.util.Scanner;

public class Program15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number");
        int n = sc.nextInt();
        if((n&1)==0){
            System.out.println(n + " is Even Number");
        }
        else
        System.out.println(n+" is Odd Number");
    }
}
