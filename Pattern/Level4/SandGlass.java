package Pattern.Level4;

import java.util.Scanner;

public class SandGlass {
    public static void main(String[] args) {
        System.out.println("enter the Row");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        printPattern(n);
    }
    public static void printPattern(int n){
        int star=n; int space=0;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=space;j++){
                System.out.print("  ");
            }
            for(int j=1; j<=star;j++){
                System.out.print("* ");
            }
            if(i<n/2+1){
                star-=2; space++;
            }
            else{
                star+=2; space--;
            }
            System.out.println();
        }
    }
}
