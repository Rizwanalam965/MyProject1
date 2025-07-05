package Pattern;

import java.util.Scanner;

public class PatternC {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintPattern(n);

    }
    public static void PrintPattern(int n)
    {
        
        for(int i=1; i<=n; i++)
        {
            for(int j=1;j<=n; j++)
            {
                if(i==1 || i==n || j==1  )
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
