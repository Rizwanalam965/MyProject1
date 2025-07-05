package Stringclass;

import Polymorphism.test;

public class Test {
    public static void main(String[] args) {
        String s1 ="harry";
        String s2 ="harry";
        System.out.println(s1);
        System.out.println(s1==s2);
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        String s = new String("java");
        System.out.println(s);

    }
  

}
