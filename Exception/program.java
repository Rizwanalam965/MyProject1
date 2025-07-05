package Exception;
import java.util.Scanner;
public class program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a");
        int a = sc.nextInt();
        System.out.println("Enter b");
        int b = sc.nextInt();
        System.out.println("main method start");
        System.out.println( (a+b));
        System.out.println( (a-b));
        System.out.println( (a*b));
        try
        {
            System.out.println( (a/b));
        }
        catch(Exception e)
        {
            System.out.println("infinity");
        }
        System.out.println("methods ends");
    }
}
