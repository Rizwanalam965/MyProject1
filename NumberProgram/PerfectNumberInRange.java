package NumberProgram;

import java.util.Scanner;

public class PerfectNumberInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the starting point: ");
        int start = sc.nextInt();
        System.out.println("ENter the end point: ");
        int end = sc.nextInt();
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isPerfect(i)) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println("\nTotal Perfect Numbers are: " + count);
    }

    public static boolean isPerfect(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                sum = sum + i;
        }
        return sum == n;
    }
}
