package Pattern;

import java.util.Scanner;

public class PatternD {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintPattern(n);

    }
    public static void PrintPattern(int n)
    {
        // int mid = n/2+1;
        for(int i=1; i<=n; i++)
        {
            for(int j=1;j<=n; j++)
            {
                if( j==1 || i==1 && j>1 && j<n || j==n && i>1 && i<n || i==n && j>1 && j<n )
                {
                    System.out.print("* ");
                }
                else
                System.out.print("  ");
            }
            System.out.println();
        }
    }
}
