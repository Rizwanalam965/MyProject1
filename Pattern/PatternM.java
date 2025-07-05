package Pattern;

import java.util.Scanner;

public class PatternM {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintPattern(n);

    }
    public static void PrintPattern(int n)
    {
        if(n%2==0)
        {
            System.out.println("Row Must be Odd !!");
            return;
        }
        int mid = n/2+1;
        for(int i=1; i<=n; i++)
        {
            for(int j=1;j<=n; j++)
            {
                if( j==1 || j==n || i==j && j<=mid || i+j==n+1 && j>mid)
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
