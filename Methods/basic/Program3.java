package Methods.basic;

public class Program3 {
    public static void test(){
        System.out.println("this is Test Method");
    }
    public static void main(String[] args) {
        System.out.println("Main Methods Start");
        demo();
        test();
        plane();
        System.out.println("Main Methods Ends");
    }
    public static void demo(){
        System.out.println("This is Demo Methods");
        test();
        
    }
    public static void  plane(){
        System.out.println("This is Plane Methods");
        test();
        demo();

    }
}
