package NumberProgram;

import java.util.Scanner;

public class NthPalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Nth Palindrome Number");
        int Nth = sc.nextInt();
        if(Nth<=0){
            System.out.println("Please Enter The Positive Integer");
            return;
        }
        int count=0;
        for ( int i = 1; ; i++) {
            if (isPalindrome(i)) {
                count++;
                if(count==Nth)
                {
                    System.out.print("The "+ Nth + " Palindrome Number is  :"+ i );
                    break;
                }
            }
        }
        sc.close();
    }
    public static boolean isPalindrome(int n) {
        int rev = 0;
        int originalNum = n;
        while (n > 0) {
            rev = 10 * rev + n % 10;
            n = n / 10;
        }
        return rev == originalNum;
    }
}
