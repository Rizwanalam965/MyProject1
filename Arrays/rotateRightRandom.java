package Arrays;

public class rotateRightRandom {
    public static void main(String[] args) {
        int [] a = {10,20,30,40,50,60};
        for(int x : a)
        System.out.print(x + " ");
        System.out.println();
        reverse(a,4,5);
        for(int x: a)
        System.out.print(x + " ");
    }
    public static void rotate(int[] a, int k) {
        if(k%a.length==0)
        return;
        k=k%a.length;
        reverse(a,0,a.length-1);
        // reverse(a, 0,k-1);
        // reverse(a, k,a.length-1);
        
    }
    public static void reverse(int [] a, int start,int end)
    {
        while(start<end)
        {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++; end--;
        }
    }
}
