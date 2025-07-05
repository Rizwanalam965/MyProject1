package NumberProgram;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        int n = sc.nextInt();
        if (isPalindrome( n)) {
            System.out.println(n+" is Palindrome Number");
        }
        else
        System.out.println(n+" is Not Palindrome Number");
    }
    public static boolean isPalindrome(int n){
        int rev=0; int originalNum=n;
        while (n>0) {
            rev= 10*rev+n%10;
            n=n/10;
        }
        return rev==originalNum;
    }
}
