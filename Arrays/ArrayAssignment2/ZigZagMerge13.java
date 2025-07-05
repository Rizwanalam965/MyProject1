package Arrays.ArrayAssignment2;

public class ZigZagMerge13 {
    public static void main(String[] args) {
        int [] a={18,20};
        int [] b={10,20,30,40};
        int [] x =merge(a,b);
        for(int y:x)
        System.out.print(y+" ");
    }
    public static int []  merge(int [] a, int []b){
        int [] c = new int[a.length+b.length];
        int indx1=0,indx2=0;
        int i;
        for( i=0; indx1<a.length && indx2<b.length; i++){

            if(i%2==0){
                c[i]= a[indx1++];
            }
            else{
                c[i]= b[indx2++];
            }
        }
        while (indx1<a.length) {
            c[i++]=a[indx1++];
        }
        while (indx2 <b.length) {
            c[i++]=b[indx2++];
        }
        return c;
    }
}
