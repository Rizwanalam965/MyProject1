package Pattern.Level6;
import java.util.Scanner;

public class Diamond {
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Row ");
        int n= sc.nextInt();
        printPattern(n);
        
    }
    public static void printPattern(int n){
        int star=1,space=n-1; 
        for(int i=1;i<=n;i++){
            for(int j=1;j<=space; j++)
                System.out.print("  ");
            
            for(int j=1;j<=star;j++)
                System.out.print("* ");
            
            if(i<n/2+1){
                star+=2; space--;
            }
            else{
            star-=2; space++;
            }   
            System.out.println();
            
        }
    }
}
