package BitwiseOperator.BitwiseAssignment;

import java.util.Scanner;

public class Program17 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter The Decimal Number");
        int n = sc.nextInt();
        String bin= "";
        while (n!=0) {
            bin= (n&1)+bin;
            n=n>>>1;
        }
        System.out.println("Binary Number is :"+bin);
    }
}
