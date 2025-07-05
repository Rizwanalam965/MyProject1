package Arrays;

public class rotateLeft {
    public static void main(String[] args) {
        // One positon rotate left
        int [] a = {10,20,30,40,50,60,70};
        rotateLeft(a);
        for(int x : a)
        System.out.print(x + " ");
    }
    public static int[] rotateLeft(int [] a)
    {
        int temp = a[0];
        for(int i=1; i<=a.length-1; i++)
        {
            a[i-1] = a[i];
        }
        a[a.length-1] =temp;
        return a;
    }
}
