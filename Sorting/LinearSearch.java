package Sorting;

public class LinearSearch {
    public static void main(String[] args) {
        int a [] ={10,45,32,65,45};
        // int  value = LinearSearch(a,30);
        
        // if(value>=0)
        // {
        //     System.out.println("value is :"+ value);
        // }
        // else
        // System.out.println("is not found");
        System.out.println(linearSearch(a,50));
    }

    public static int linearSearch(int [] a , int target)
    {
        for(int i=0; i<a.length; i++)
        {
            if(a[i]==target)
            return target;
        }
        return -1;
    }
    
}
