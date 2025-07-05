package Arrays.ArrayAssignment2;

public class RotateRigh20 {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50};
        for(int p:a)
        System.out.print(p +" ");
        System.out.println();
        int [] b=rotate(a);
        for(int x: b)
        System.out.print(x+" ");

    }
    public static int[]  rotate(int [] a){
        int temp= a[a.length-1];
        for(int i=a.length-2; i>=0; i--){
            a[i+1] = a[i];
        }
        a[0] =temp;
        return a;
    }
}
