package Arrays.ArrayAssignment2;

public class ReverseArray15 {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50,60};
        for(int x1 : a)
        System.out.print(x1+" ");
        System.out.println();
        int[] n=reverse(a);
        for(int x:n)
        System.out.print(x+" ");

    }
    public static int[]  reverse(int [] a){
        int lastIndex=a.length-1;
        for(int i=0; i<a.length/2;i++){
            int temp =a[i];
            a[i] = a[lastIndex-i];
            a[lastIndex-i] =temp;
        }
        return a;
    }
}
