package Exception;
import java.util.InputMismatchException;
import java.util.Scanner;

public class User{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{

            System.out.println("main method start");
            System.out.println("enter the  1st Num");
            int a = sc.nextInt();
            System.out.println("enter the 2nd num");
            int b = sc.nextInt();
            int res = a/b;
            System.out.println("res = "+ res);
        }
        catch(ArithmeticException a)
        {
            System.out.println(" A number cannot be divide by 0");
        }
        catch(InputMismatchException e)
        {
            System.out.println("please insert the proper data");
        }
        System.out.println("main method ends");
        sc.close();


    }

}
