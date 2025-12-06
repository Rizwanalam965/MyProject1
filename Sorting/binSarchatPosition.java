package Sorting;

import java.util.Scanner;

public class binSarchatPosition {
    public static void main(String[] args) {
        int a [] ={12,14,20,24,30,35,48,50,60};
        System.out.println("Enter the element to search");
    Scanner sc = new Scanner(System.in);
    int element=sc.nextInt();
    System.out.println(binSarch(a,0, a.length, element));
    }

    public static int  binSarch(int [] a ,int start, int end,  int element)
    {

        if (start<=end)
        {

            int mid=start+(end-start)/2;
            if(a[mid]==element)
            return mid;
            if(a[mid]>element)
            return binSarch(a,mid-1,start,element);//end=mid-1
            else
            return binSarch(a,mid+1,start,element); //start=mid+1


        }
        return -1;
        
    }
}

