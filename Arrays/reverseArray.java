package Arrays;

public class reverseArray {


    public static void main(String[] args) {
        int []  a= {10,10,-10,40,50,60,70};
        for(int x : a)
        System.out.print(x+" ");
        System.out.println();
        reversearray(a);
        for(int x : a)
        System.out.print(x+" ");
    }
    public static int[] reversearray(int a[])
    {
    int lastIndex = a.length-1;
        for(int i=0; i<a.length/2; i++)
        {
            int temp = a[i];
            a[i] = a[lastIndex-i];
            a[lastIndex-i] = temp;
        }
        return a;
    }
}
