package Arrays.ArrayAssignment2;

public class EndAccessElement {
    public static void main(String[] args) {
        int [] a= {2,3,4,5,6,7,8};
        getElement(a);
    }
    public static void getElement(int [] a){
        int lastIndex= a.length-1;
        for(int i=lastIndex; i>=0; i--){
            System.out.print(a[i] +" ");
        }
    }
}
