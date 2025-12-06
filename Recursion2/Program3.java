package Recursion2;

public class Program3 {
    // ! Print Number 10 to 1
    public static void main(String[] args) {
        test(10);
    }
    public static void test(int n){
        if(n>=1){
            System.out.println(n);
            test(n-1);
        }
    }
}
