package Pattern;

import java.util.Scanner;

public class PatternV {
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
            System.out.println("Number of Row must be odd");
            return;
        }
        int mid = n/2+1;
        int p=1,q=n;
        for(int i=1; i<=n; i+=2)
        {
            for(int j=1; j<=q; j++)
            {
                if(j==p || j==q    )
                {
                    System.out.print("* ");
                }
                else
                System.out.print("  ");
            }
            p++; q--;
            System.out.println();
        }
    }
}
