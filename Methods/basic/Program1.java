package Methods.basic;

public class Program1 {
    public static void test() {
        System.out.println("This is The Test Method");

    }

    public static void main(String[] args) {
        System.out.println(" Main Method Start");
        demo();
        test();
        demo();
        System.out.println("Main method ends");
    }

    public static void demo() {
        System.out.println("This is demo Method");
    }
}
