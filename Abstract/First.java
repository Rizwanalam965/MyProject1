import Polymorphism.test;

public abstract class First {
    public static void m1(){
        System.out.println("this is m1 method");
    }
    public abstract void test();
    
    public static void main(String[] args) {
        test t;
        t=new test();
    }
}
