package Arrays.ArrayAssignment2;

public class DiffOfBiggestAndSmallest1 {
    public static void main(String[] args) {
        int [] a= {2,3,4,5,6,7,8,9};
        int diff =getDiffValue(a);
        System.out.println(diff);
    }
    public static int getDiffValue(int []a){
        int biggest=a[0], smallest=a[0];
        int diff=0;
        for(int i=0; i<a.length; i++){
            if(a[i]>biggest)
            biggest=a[i];
            if(a[i]<smallest)
            smallest=a[i];
        }
        System.out.println("Big is :"+biggest);
        System.out.println("smallest is :"+ smallest);
        return  biggest-smallest;

    }
}
