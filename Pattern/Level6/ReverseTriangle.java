package Pattern.Level6;

import java.util.Scanner;

public class ReverseTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your row ");
        int n=sc.nextInt();
        printPattern(n);
        
    }
    public static void printPattern(int n){
        int star=2*n-1; int space =0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=star;j++){
                System.out.print("* ");
            }
            star-=2; space++;
            System.out.println();
        }
    }
}
