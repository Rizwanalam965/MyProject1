package Arrays2;

import java.util.Scanner;

public class CheckEvenOdd {
    public static void main(String[] args) {
        System.out.println("Enter you number");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        String [] result ={"even", "odd"};
        System.out.println(n + " is "+ result[n%2]);
    }
}
