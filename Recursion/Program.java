package Recursion;

public class Program {
    static int count =1;
    public static void main(String[] args) {
        System.out.println("main methods start");
        test();
        System.out.println("main method ends");
    }

    public static void test(){
        count++;
        if(count<4){
            System.out.println("if block"+ count);
            test();
            System.out.println("if  ends");
        }
        else
        {
            System.out.println("else block "+ count);

        }

    }
}
