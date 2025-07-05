package Arrays.ArrayAssignment2;

public class SumElementDivByThree {
    public static void main(String[] args) {
        int [] a ={2,3,4,5,6,7,8};
        getElementDiv(a);
    }
    public static void getElementDiv(int []a){
        int sum=0;
        for(int i=0 ;i<a.length; i++){
            if(a[i]%3==0){
                sum = sum+a[i];
            }
        }
        System.out.println(sum);
    }
}
