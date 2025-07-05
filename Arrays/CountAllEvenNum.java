package Arrays;

public class CountAllEvenNum {
    public static void main(String[] args) {
        int [] a= {2,3,4,5,9,7,8,10,11,12};
        countEvenNum(a);
    }

    public static void countEvenNum(int [] a){
        int count=0;
        for(int i=0; i<a.length; i++){
            if(a[i]%2==0)
            count++;
        }
        System.out.println("Even Number of count is :"+count);
    }
}
