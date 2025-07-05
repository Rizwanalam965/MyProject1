package Sorting;

public class InsertionSort {
    public static void main(String[] args) {
        int [] a = {12,11,10,8,4};
        for(int x : a)
        System.out.print(x +" ");
        System.out.println();

        InsertionSort(a);
        for(int x : a)
        System.out.print(x +" ");

    }
    public static void InsertionSort(int a [])
    {
        for(int i=1 ; i<a.length; i++)
        {
            int key = a[i];
            int j= i-1;
            while(j>=0 && a[j]>key)
            {
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;
        }
    }
}
