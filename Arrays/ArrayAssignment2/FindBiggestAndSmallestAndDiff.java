package Arrays.ArrayAssignment2;

public class FindBiggestAndSmallestAndDiff {
    public static void main(String[] args) {
        int [] a= {10,20,30,40,50,90,5};
        getDiffBigAndSmallArr(a);
    }
    public static void getDiffBigAndSmallArr(int [] a){
        int biggest= a[0], smallest= a[0]; 
        int diff=0;
        for(int i=0; i<a.length; i++){
            if(a[i]>biggest)
            biggest=a[i];
            else if(a[i]<smallest && a[i]!= biggest)
            smallest=a[i];
        }
        System.out.println("Biggest is :"+ biggest);
        System.out.println("smallest is :"+smallest);
        diff=biggest-smallest;
        System.out.println("difference is :"+diff);
    }
}
