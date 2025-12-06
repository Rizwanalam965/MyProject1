package Recursion2;

//!Print Squares of each Numbers from 1 to 10
public class Program6 {
    public static void main(String[] args) {
        test(1);
    }
    public static void test(int n){
        if(n<=10){
            System.out.println(n +" Square is : "+ n*n);
            test(n+1);
        }
    }
}
