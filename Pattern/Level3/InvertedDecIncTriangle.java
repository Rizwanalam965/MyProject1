package Pattern.Level3;

import java.util.Scanner;

public class InvertedDecIncTriangle {
    public static void main(String[] args) {
        System.out.println("enter the Row");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        printPattern(n);
    }
    public static void printPattern(int n){
        int star=n; int space=0; int num=n;
        for(int i=1; i<=n;i++){
            int temp=num;
            for(int j=1;j<=space;j++){
                System.out.print("\t");
            }
            for(int j=1;j<=star;j++){
                System.out.print(num-- +"\t");
            }
            star--; space++;
            num=temp+n-1;
            System.out.println();
        }
    }
}
