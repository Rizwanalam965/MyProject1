package Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int [] a = {30,20,10,5,25};
        SelectionSort(a);
        for(int x:a)
        System.out.print(x +" ");
    }
    public static void SelectionSort(int [] a)
    {
        for(int i= 0; i<a.length-1; i++)
        {
            int min = a[i] , minIndex=i;
            for(int j=i+1; j<a.length; j++)
            {
                if(a[j]<min)
                {
                    min=a[j];
                    minIndex=j;
                }
            }
            a[minIndex]=a[i];
            a[i]=min;
        }
    }
}
