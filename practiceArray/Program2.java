package practiceArray;

public class Program2 {
    public static void main(String[] args) {
        int  [] a = {2,3,4,5};
        int lastIndex = a.length-1;
        for(int i=0; i<a.length; i++){
            System.out.println(a[lastIndex-i]);
        }
        
    }
}
