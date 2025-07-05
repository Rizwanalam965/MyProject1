package Arrays.ArrayAssignment2;

public class PrintReverseOrder4 {
    public static void main(String[] args) {
        int [] a= {1,2,3,4,5,6,7};
        reversOrder(a);
    }
    public static void reversOrder(int [] a){
        int lastIndex=a.length-1;
        for(int i=0; i<a.length; i++){
            System.out.println(a[lastIndex-i]);
        }
        System.out.println("=====================");
        for(int i=a.length-1;i>=0;i--){
            System.out.println(a[i]);
        }
    }

}


