package Arrays.ArrayAssignment2;

public class Reverse1stHalf2ndHalf16 {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50,60,70};
        int [] n = reverse(a,0,a.length-1);
        for(int x: n)
        System.out.print(x);
    }
    public static int[]  reverse(int [] a, int low,int high){
        int mid = low+high-low/2;
        while (low<mid || mid+1<high) {
            int temp=a[low];
            a[low]= a[high];
            a[high] =temp;
            low++; high--;
        }
        return a;
    }
}
