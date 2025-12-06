package NumberProgram;

import java.util.Scanner;

public class Power {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The base Number ");
        int base = sc.nextInt();
        System.out.println("Enter The exponent Number ");
        int exponent= sc.nextInt();

        //! using loop
        // int result=1;
        // for(int i=1;i<=exponent;i++){
        //     result= result*base;
        // }
        // System.out.println("The result is :"+result);

        System.out.println("The result is :"+Math.pow(base, exponent));



    }
}
