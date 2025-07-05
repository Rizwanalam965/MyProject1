package Arrays.ArrayAssignment2;

import java.util.Scanner;

public class RangePalindrome {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size :");
        int size=sc.nextInt();
        int [] a = storePalindrome(size);
        for(int p : a){
            System.out.print("[" +p+ "]");
        }
sc.close();
    }
    public static int [] storePalindrome(int n){
        int []  a = new int[n];
        int index=0;
        for(int i=0; ; i++){
            if(isPalindrome(i)){
                a[index++] = i;
            }
            if(index==n){
                break;
            }
        }
        return a;
    }

    public static boolean isPalindrome(int i){
        int pal=0,orig = i;
        while (i>0) {
           int rem=i%10;
           pal= pal*10+rem;
           i=i/10;
        }
        return pal==orig;
    }
}

