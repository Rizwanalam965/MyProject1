package Pattern;

import java.util.Scanner;

public class Cross {
    public static void main(String[] args) {
        System.out.println("Enter the Row ");
        
        Scanner se = new Scanner(System.in);
        int n = se.nextInt();
        PatternPrint(n);
    }
    public static void PatternPrint(int n)
    {
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=n; j++)
            {
                if(i==j ||i+j==n+1)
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
