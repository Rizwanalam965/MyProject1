package Arrays;

import java.util.Scanner;

public class InsertArray {
    public static void main(String[] args) {
        System.out.println("Enter the size of Array");
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int [] a= new int[size];
        for(int i=0; i<a.length; i++){
            System.out.println("Enter the element : "+(i+1)+" is : ");
            a[i]= sc.nextInt();
        }
        System.out.println("===All elements are===");
        for(int p : a){
            System.out.print(p+" ");
        }
    }
}
