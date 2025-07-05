package Pattern;

import java.util.Scanner;

public class Butterfly {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        PrintPattern(n);
    }
    public static void PrintPattern(int n)
    {
        int sStar=1; int eStar=n; int mid= n/2+1;
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=n; j++){
                if(j<=sStar || j>=eStar){
                System.out.print("* ");
            }
            else
            System.out.print("  ");
            }
            if(i<mid){
                sStar++; eStar--;
            }
            else{
                sStar--; eStar++;
            }
            System.out.println();
        }
        
    }

}
