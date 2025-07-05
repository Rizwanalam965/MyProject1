package BitwiseOperator.BitwiseAssignment;

import java.util.Scanner;

public class Program18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int n= sc.nextInt();
        int num=n;
        int count=0;
        while (n!=0) {
            if((n&1)==1){
                count++;
            }
            n=n>>>1;
        }
        System.out.println("The Total Number of Set bit "+ num +" is :"+count);
    }
}
