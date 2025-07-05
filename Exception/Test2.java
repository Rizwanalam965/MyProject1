package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try
        {
            System.out.println("Enter the first number");
            double a = sc.nextDouble();
            System.out.println("Enter the second Number");
            double b= sc.nextDouble();
            System.out.println("choose Your operation  1.addition 2.subtraction 3.Multiplication 4.division");
            int choice = sc.nextInt();
            sc.close();
            switch(choice){
            case 1 : System.out.println(a+b);
            break;
            case 2 : System.out.println(a-b);
            break;
            case 3 : System.out.println(a*b);
            break;
            case 4 : System.out.println(a/b);
            break;
            default : System.out.println("Enter your choice");
            }
        }
        catch(ArithmeticException e)
        {
            System.out.println(" A number cannot divided by 0  ");
        }
        catch(InputMismatchException i)
        {
            System.out.println("please insert the valid data");
        }
        catch(Exception e)
        {
            System.out.println("something went wrong");
        }
        finally{
            System.out.println("Thankyou for using this application");
        }
    }

}
