public class BinarySearch2 {
    public static void main(String[] args) {
        int [] a= {12,14,20,24,30,35,48,50,60};
        int index = BinarySearch(a,6);
        if(index >=0){
            System.out.println("Element is Found at index "+ index);
        }
        else System.out.println("Element is NOt Found ");
    }
    public static int BinarySearch(int[] a , int key){
        int low = 0;
        int high= a.length-1;
        while(low<=high){
            int mid = low+(high+low)/2;
            if(a[mid]==key){
                return mid;
            }
            else if(a[mid]>key)
            high=mid-1;
            else
            low = mid+1;
        }
        return -1;
    }
}
