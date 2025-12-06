package Sorting;

public class BinarySearch {
    public static void main(String[] args) {
        int [] a = {10,20,20,30,50};
        // int [] a1 = Array.sort(a);
        System.out.println(binarySearch(a,50));
    }

    public static int  binarySearch(int [] a , int target)
    {
        int si= 0;
        int ei = a.length-1;
        while (si<=ei) {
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
