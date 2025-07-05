package Arrays.ArrayAssignment2;

public class MergeArray12 {
    public static void main(String[] args) {
        int [] a= {2,3,4};
        int [] b= {5,6,7,8};
        int [] result =merge(a,b);
        for(int x:result )
        System.out.print(x);


    }
    public static int []  merge(int[] a, int [] b){
        int [] c = new int[a.length+b.length];
        for(int i=0; i<a.length;i++){
            c[i]=a[i];
        }
        for(int i=0;i<b.length; i++){
            c[a.length+i]=b[i];
        }
        return c;
    }
}
