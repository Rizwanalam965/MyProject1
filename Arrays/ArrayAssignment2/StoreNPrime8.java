package Arrays.ArrayAssignment2;

import java.util.Scanner;

import Exception.checked;

public class StoreNPrime8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your size :");
        int size=sc.nextInt();
        int [] a = StorePrimeNumber(size);
        for(int y :a){
            System.out.print(y +" ");
        }
        sc.close();
    }
    public static int []  StorePrimeNumber(int n){
        int [] a = new int[n];
        int index=0;
        for(int i=2; ; i++){
            if(isprime(i)){
                a[index++] = i;
            }
            if(index==n){
                break;
            }
        }
        return a;
    }
    public static boolean isprime(int i){
        if(i<=1){
        return false;
        }
        if(i==2||i==3){
        return true;
        }
        if(i%2==0){
        return false;
        }
        for(int j=3; j*j<=i; j+=2 ){
            if(i%j==0){
            return false;
        }
    }
    return true;
    }
}
