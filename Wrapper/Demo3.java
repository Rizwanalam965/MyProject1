package Wrapper;

public class Demo3 {
    public static void main(String[] args) {
        // ! toString() Convert into Any data into String formate
        int a= 2344;
        String  b = Integer.toString(a);
        System.out.println(b);
        System.out.println("Total Digit of Length is "+b.length());//4


        System.out.println("============================================");
        double d = 34.45567;
        String s = Double.toString(d);
        System.out.println(s);
        System.out.println("Total Digit of Length is :"+s.length());
    }
}
