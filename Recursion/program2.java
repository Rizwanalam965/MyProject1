package Recursion;

public class program2 {
    public static void main(String[] args) {
        printNum(1);
    }

    public static void  printNum(int n){
        // To print 1 to 10 using recursion
        if(n<=10){
            System.out.println(n);
            printNum(n+1);
        }
    }
    
}
