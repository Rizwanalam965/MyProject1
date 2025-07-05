package Arrays;

import java.util.Scanner;

public class EvenAndOddWithoutCondition {
    public static void main(String[] args) {
        System.out.println("Enter the Number");
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        getEvenOdd(a);
        sc.close();
    }
    public static void getEvenOdd(int a){
        String [] result ={"even","odd"};
        System.out.println(result[a%2]);
    }
}
