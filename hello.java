import java.util.Scanner;

class hello{
    public static void main(String [] args){
        System.out.println("Enter a");
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("Enter b");
        int b=sc.nextInt();
        int sum = a+b;
        System.out.println(sum);
    }
}