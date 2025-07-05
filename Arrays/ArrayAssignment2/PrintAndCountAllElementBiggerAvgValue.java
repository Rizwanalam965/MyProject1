package Arrays.ArrayAssignment2;

public class PrintAndCountAllElementBiggerAvgValue {
    public static void main(String[] args) {
        int a [] = {1,2,3,4,5,6,7,8,9,10,};
        getSumAndAvg(a);
    }
    public static void getSumAndAvg(int [] a){
        int sum=0; int avg =0;
        int count=0;
        for(int i=0; i<a.length; i++){
            sum=sum+a[i];
            avg = sum/a.length;
        }
        for(int i=0 ; i<a.length; i++){
            if(a[i]>avg)
            System.out.println(a[i]);
            count++;
        }
        System.out.println("Total BIgger of Element Value than Avg is :"+ count);
    }
}
