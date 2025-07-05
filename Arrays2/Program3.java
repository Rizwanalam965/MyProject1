package Arrays2;

public class Program3 {
    public static void main(String[] args) {
        int [] a= new int[5];
        for(int x : a)
        System.out.print(x +" ");
        System.out.println();
        a[0]=28;
        a[1]=10;
        for(int x1 : a)
        System.out.print(x1 +" ");
        System.out.println();
        
        // Array has no method it has variable  length variable
        System.out.println("array of length is ! "+ a.length);
    }
}
