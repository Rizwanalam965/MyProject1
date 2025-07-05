package Arrays;

import java.util.Scanner;

public class removeElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] a ={10,20,30,40,50,60,70};
        System.out.println("Enter The Removing Index");
        int removeIndex = sc.nextInt();
        for(int x:a)
        System.out.print(x +" ");
        System.out.println();
        a=removeElement(a,removeIndex);
        for(int x:a)
        System.out.print(x + " ");
    }
    public static int[] removeElement(int [] a ,int removeIndex)
    {
        if(removeIndex >= a.length)
        {
            System.out.println("invalid Index provided");
            return a;
        }
        int [] b = new int[a.length-1];
        for(int i=0; i<b.length; i++)
        {
            if(i<removeIndex)
                b[i] = a[i];
            else
                b[i] = a[i+1];
        }
        return b;
    }
}
