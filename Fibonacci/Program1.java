package Fibonacci;

public class Program1 {
    public static void main(String[] args) {
        fibo(3);
    }
    public static int fibo(int n){
        int a=0, b=1;
        System.out.print(a+" "+b+" ");
        for(int i=0; i<=10;i++){
            int c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
        return n;
    }
}
