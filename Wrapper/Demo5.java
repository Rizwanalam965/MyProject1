package Wrapper;

public class Demo5 {
    public static void main(String[] args) {
        // ?! compareTo()
        // e1>e2 ===> +ve
        // e1<e2 ===> -ve
        // e1==e2 ==> 0
        Integer a=30;
        Integer b=40;
        Integer c=50;
        Integer d=50;
        System.out.println("a is Not greater than b :"+a.compareTo(b));
        System.out.println("b is greater then a :"+b.compareTo(a));
        System.out.println("c is Equal to d :"+c.compareTo(d));
    }
}
