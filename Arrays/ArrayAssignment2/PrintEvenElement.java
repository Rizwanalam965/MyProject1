package Arrays.ArrayAssignment2;

public class PrintEvenElement {
    public static void main(String[] args) {
        int  [] a= {2,3,5,6,7,8,9,10,11,12,20,30};
        printEven(a);
    }
    public static void printEven(int [] a){
        for(int i=0; i<a.length; i++){
            if(a[i]%2==0)
            System.out.println(a[i]);
        }
    }
}
