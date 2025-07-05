package Pattern.Level4;

import java.util.Scanner;

public class Butterfly {
     public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        printPattern(n);
    }
    public static void printPattern(int n){
        int p=1; int q=n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n;j++){
                if(j<=p || j>=q)
                System.out.print("* ");
            else
            System.out.print("  ");
            }
            if(i<n/2+1){
                p++;  q--;
            }
            else{
                p--; q++;
            }
            System.out.println();
        }
    }
}
