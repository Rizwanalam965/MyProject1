package Wrapper;

import javax.management.ObjectName;

public class Demo6 {
    public static void main(String[] args) {
        // ! With The Help of  Wrapper class we can store any type of Data into its Object Form
        Object o1 = 123;
        Object o2 = "abcdefgh";
        Object o3 = '@';
        Object o4 = 234.45;
        Object o5 = true;
        Object o6 = 56.5f;
        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println(o4);
        System.out.println(o5);
        System.out.println(o6);
        System.out.println(((String)o2).length());
    }
}
