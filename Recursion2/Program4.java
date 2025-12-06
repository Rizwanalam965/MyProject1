package Recursion2;

public class Program4 {
// ! Print Number 1 to 10
    public static void main(String[] args) {
        test(1);
    }
    public static void test(int n){
        if(n<=10){
            System.out.println(n);
            test(n+1);
        }
    }
}
