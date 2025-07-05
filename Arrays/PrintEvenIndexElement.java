package Arrays;

public class PrintEvenIndexElement {
    public static void main(String[] args) {
        int [] a = {10,20,30,40,50,60,70,80};
        evenIndexElement(a);
    }
    public static void  evenIndexElement(int [] a){
        for(int i=2; i<a.length;i++){
            if(i%2==0)
            System.out.println(a[i]);
        }
    }
}
