package NumberProgram;

import java.util.Scanner;

public class PalindromeInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Range");
        int range = sc.nextInt();
        int i; int count=0;
        for ( i = 1; i <= range; i++) {
            if (isPalindrome(i)) {
                count++;
                System.out.print(i +" " );
            }
        }
        System.out.println("\n"+"The Total Palindrome Number is :"+ count);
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
