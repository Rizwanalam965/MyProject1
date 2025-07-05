package Arrays.ArrayAssignment2;

public class MinAndSecondMin27 {
    public static void main(String[] args) {
        int []  a = {10,8,5,10,10};
        secondMinAndMid(a);
        // for(int x :a)
        // System.out.println(x);
    }
    public static void  secondMinAndMid(int [] a){
        int min=a[0]; int secondMin=Integer.MAX_VALUE;
        for(int i=0; i<a.length;i++){
            if(a[i]<min){
                secondMin=min;
                min=a[i];
            }
        }
        System.out.println("Min value is :"+min);
        System.out.println("Second Min value is:"+secondMin);
    }
}
