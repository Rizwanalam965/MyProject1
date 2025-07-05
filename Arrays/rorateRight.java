package Arrays;

public class rorateRight {
    public static void main(String[] args) {
        int [] a = {10,20,30,40,50,60,70};
        for(int x : a)
        System.out.print(x + " ");
        System.out.println();
        rotateRight(a);
        for(int x : a)
        System.out.print(x + " ");

    }
    public static int[] rotateRight(int [] a)
    {
        int temp= a[a.length-1];
        for(int i = a.length-2; i>=0; i--)
        {
            a[i+1] = a[i];
        }
        a[0]=temp;
        return a;
    }
    
}
