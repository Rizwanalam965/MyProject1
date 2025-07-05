package Arrays;

import java.util.Scanner;

public class insertElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] a = {10,20,30,40,50,60};
        System.out.println("Enter the Index");
        int index =sc.nextInt();
        System.out.println("Enter the Value");
        int value= sc.nextInt();
        for(int x: a)
        System.out.print(x +" ");
        System.out.println();
        int [] b = insertElement(a, index, value);
        for(int x: b)
        System.out.print(x+ " ");
    }
    public static int[] insertElement(int [] a , int index, int value)
    {
        if(index <0 || index >= a.length)
        {
            System.out.println("Invalid  index provided ");
            return a;
        }
        int []  b = new int[a.length+1];
        for(int i=0; i<b.length; i++)
        {
            if(i<index)
            {
                b[i] = a[i];
            }
            else if(i==index)
            {
                b[i]=value;
            }
            else if(i>index)
            {
                b[i] = a[i-1];
            }
        }
        return b;
    }

}
