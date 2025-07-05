package Pattern.Level5;

import java.util.Scanner;

public class Diamond2 {
    public static void main(String[] args) {
        System.out.println("Enter the Row");
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        printPattern(n);
    }
    public static void printPattern(int n){
        int star=1; int space=n/2; 
        for(int i=1; i<=n; i++){
            for(int j=1;j<=space; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*star-1;j++){
                if(j%2==1)
                System.out.print("* ");
                else
                System.out.print("  ");
            }
            if(i<n/2+1){
                star++; space--;
            }
            else{
                star--; space++;
            }
            
            System.out.println();
        }
    }
}
