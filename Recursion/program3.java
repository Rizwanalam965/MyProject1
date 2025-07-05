package Recursion;

public class program3 {
    public static void main(String[] args) {
        printNum(1);

    }

    public static void  printNum(int n){
        if(n<=3){
            printNum(n+1);
            System.out.println(n);
        }
    }
    
}
