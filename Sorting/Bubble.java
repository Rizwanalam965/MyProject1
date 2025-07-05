package Sorting;
import java.util.Arrays;

public class Bubble {
    public static void main(String[] args) {
        int [] a= {10, 20, 36, 50, 60};
        BubbleSort(a);
        for(int x:a)
        System.out.print(" "+ x);
    }
    public static void  BubbleSort(int[] a){
        for(int i= 0; i<a.length-1; i++)
        {
            int count =0;
            for(int j=0; j<a.length-1-i; j++)
            {
                if(a[j]> a[j+1])
                {
                    int temp = a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    count++;
                }
            }
            if(count==0)
            return;
        }
    }
}

