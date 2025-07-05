package BitwiseOperator.BitwiseAssignment;

public class Program16 {
    public static void main(String[] args) {
        int a=18;
        int b=30;
        System.out.println("Before Swap");
        System.out.println("a is :"+a);
        System.out.println("b is :"+b);
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("After Swap");
        System.out.println( " a is ="+a );
        System.out.println( " b is ="+a );
    }
}
