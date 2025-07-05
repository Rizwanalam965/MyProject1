package Methods.basic;

public class Program2 {
    public static void test(){
        System.out.println("This is Test Methods");
    }
    public static void main(String[] args) {
        System.out.println(" Main Methods Start");
        demo();
        System.out.println("Main Methods Ends");
    }
    public static void demo(){
        System.out.println("this is Demo Methods");
        test();
    }
}
