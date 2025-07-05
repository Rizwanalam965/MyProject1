package Fibonacci;

import java.util.Scanner;;

public class FibonacciBetween {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the start number :");
        int start = sc.nextInt();
        System.out.println("Enter the end number :");
        int end = sc.nextInt();
        for (int n = start; n <= end; n++) {
            int fb = isFibonacci(n);
            System.out.print(fb + " ");
        }
        sc.close();
    }

    public static int isFibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int n1 = 0, n2 = 1, n3 = 0, i = 0;
        while (i <= n - 2) {
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            i++;
        }
        return n3;
    }
}
