package Pattern;

import java.util.Scanner;

public class PatternK {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintPattern(n);

    }
    public static void PrintPattern(int n)
    {
        int mid = n/2+1;
        int p =mid;
        for(int i=1; i<=n; i++)
        {
            for(int j=1;j<=n; j++)
            {
                if(j==1 || j==p  )
                {
                    System.out.print("* ");
                }
                else
                System.out.print("  ");
            }
            if(i<mid)
            p--;
            else
            p++;
            System.out.println();
        }
    }
}
