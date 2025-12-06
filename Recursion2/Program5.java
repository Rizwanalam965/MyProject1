package Recursion2;

public class Program5 {
    // ! Print Number 10 to 1
    public static void main(String[] args) {
        test(1);
    }
    public static void test(int n){
        if(n<=10){
            test(n+1);
            System.out.println(n);
        }
    }
}
