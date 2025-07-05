package Arrays.ArrayAssignment2;

public class PrintSumAndAvg {
    public static void main(String[] args) {
        int a [] = {1,2,3,4,5,6,7,8,9,10,10};
        getSumAndAvg(a);
    }
    public static void getSumAndAvg(int [] a){
        int sum=0; int avg =0;
        for(int i=0; i<a.length; i++){
            sum=sum+a[i];
             avg = sum/a.length;
        }
        System.out.println("Sum of Array of Digit is :" + sum);
        System.out.println("Array of avg is :"+ avg);
    }
}
