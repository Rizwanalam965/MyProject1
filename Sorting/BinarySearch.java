package Sorting;

public class BinarySearch {
    public static void main(String[] args) {
        int [] a = {16,19,20,30,50,90};
        System.out.println(binarySearch(a,90));
    }

    public static int  binarySearch(int [] a , int target)
    {
        int si= 0;
        int ei = a.length-1;
        while (si<ei) {
            int mid=si+ei-si/2;
            if(a[mid]==target)
            return mid;
            if(a[mid]<target)
            si=mid+1;
            else
            ei=mid-1;
        }
        return -1;
    }
}
