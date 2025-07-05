package NumberProgram;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Factorial Number");
        int n=sc.nextInt();
        printFactorial(n);

    }
    public static void printFactorial(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact = fact*i;
        }
        System.out.println(fact);
    }
}
