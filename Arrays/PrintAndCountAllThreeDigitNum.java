package Arrays;

public class PrintAndCountAllThreeDigitNum {
    public static void main(String[] args) {
        int [] a= {10,20,100,101,30,200,40,201,5};
        getThreeDigitAndCount(a);
    }
    public static void  getThreeDigitAndCount(int [] a){
        int count=0;
        for(int i=0; i<a.length;i++){
            if(a[i]>=100 && a[i]<=999){
                count++;
                System.out.println(a[i]);
            }
        }
        System.out.println("All Three Digit Count is : "+ count);
    }
}
