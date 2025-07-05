package Pattern;

import java.util.Scanner;

public class PatternX {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintPattern(n);

    }
    public static void PrintPattern(int n)
    {
        if(n%2==0){
            System.out.println("Row must be Odd !!");
            return;
        }
        
        for(int i=1; i<=n; i++)
        {
            for(int j=1;j<=n; j++)
            {
                if( i==j || i+j==n+1)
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
