package Arrays.ArrayAssignment2;

import java.util.Scanner;

public class RemoveIndex18 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter You Index");
        int [] a = {10,20,30,40};
        for(int x:a)
        System.out.print(x+" ");
        System.out.println();
        int removeIndex =sc.nextInt();
        int[] b = removeElement(a,removeIndex);
        for(int p: b)
        System.out.print(p+" ");
    }
    public static int [] removeElement(int [] a, int removeIndex){
        if(removeIndex>a.length){
            System.out.println("Index is not valid provide the valid Index ");
            return a;
        }
        int [] b = new int [a.length-1];
        for(int i=0; i<b.length; i++){
            if(i<removeIndex){
                b[i]=a[i];
            }
            else{
                b[i]=a[i+1];
            }
        }
        return b;
    }
}
