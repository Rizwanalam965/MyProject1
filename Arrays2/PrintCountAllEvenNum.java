package Arrays2;

public class PrintCountAllEvenNum {
    public static void main(String[] args) {
        int a [] = {1,2,3,4,5,6,7,8,9,10,11,12};
        int Count=0;
        for(int i=0; i<a.length; i++){
            if(a[i]%2==0){
                System.out.println(a[i]);
                Count++;
            }
        }
        System.out.println("Count of all Even number is :"+Count);
    }
}
