package Wrapper;

import Arrays.sumofisPrime;

public class Demo1 {
    public static void main(String[] args) {
        // ! AutoBoxing ,Boxing
        int a = 10;
        Integer b= a;
        double p =23.5;
        Double d=p;
        System.out.println("a is primitive type data :"+a);
        System.out.println("b is Object type data :"+a);
        System.out.println("d is Object type data :"+d);

        System.out.println("===================================");
         // ! AutoUnBoxing ,UnBoxing
        Integer x = 30;
        int x1 = x;
        System.out.println("x is Object type data "+x);
        System.out.println("x1 is Primitive type data "+x1);
    }
}
