package Variables;

public class Program7 {
    public static void main(String[] args) {
        int x=20;
        System.out.println(x);
        {
            int y=40;
            System.out.println(y);
            System.out.println(x);
        }
        System.out.println(x);
        // System.out.println(y); 
        // y cant be Access outside of block
    }
}
