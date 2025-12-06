package Recursion2;

//!Print Table of a Number
import java.util.Scanner;

public class Program7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number ");
        int n = sc.nextInt();
        printTable(n,1);
    }
    public static void printTable(int n ,int i){
        if(i<=10){
            System.out.println(n+" * "+i +" =  "+ n*i);
            printTable(n,i+1);
        }
    }
}
