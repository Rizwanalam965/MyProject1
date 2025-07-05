package Arrays;

public class SumAndAverage {
    public static void main(String[] args) {
        int [] a = {2,3,4,5,6,7,8};
        int sum=0;
        for(int x:a){
            sum+=x;
        }
        System.out.println(sum);
        System.out.println(sum/a.length);
        
        
    }
}
