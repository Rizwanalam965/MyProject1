import java.util.Scanner;

public class AdditionArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input first matrix
        System.out.println("Enter First Matrix Row Size:");
        int r1 = sc.nextInt();
        System.out.println("Enter First Matrix Column Size:");
        int c1 = sc.nextInt();
        int[][] a = new int[r1][c1];
        System.out.println("Enter elements of First Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Input second matrix
        System.out.println("Enter Second Matrix Row Size:");
        int r2 = sc.nextInt();
        System.out.println("Enter Second Matrix Column Size:");
        int c2 = sc.nextInt();
        int[][] b = new int[r2][c2];
        System.out.println("Enter elements of Second Matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        // Display both matrices
        System.out.println("Matrix 1:");
        printMatrix(a);
        System.out.println("Matrix 2:");
        printMatrix(b);

        // Perform addition
        add(a, r1, c1, b, r2, c2);
    }

    public static void add(int[][] a, int r1, int c1, int[][] b, int r2, int c2) {
        if (r1 != r2 || c1 != c2) {
            System.out.println("Invalid Input: Matrix addition not possible.");
            return;
        }

        int[][] sum = new int[r1][c1];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Addition of Two Matrices:");
        printMatrix(sum);
    }

    public static void printMatrix(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
