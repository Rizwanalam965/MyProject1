package Arrays;

public class reverseArray2 {
    public static void main(String[] args) {
        int a [] = {10,20,30,40,50,60,4};
        reverseArray2(a);
        for(int x: a)
        System.out.print(x +" ");
    }
    public static void reverseArray2(int [] a){
        int lastIndex= a.length-1;
        for(int i=0 ; i<lastIndex-i; i++){
            if(lastIndex-i>i){
                int temp= a[i];
                a[i]=a[lastIndex-i];
                a[lastIndex-i]=temp;
            }
        }
    }
}
