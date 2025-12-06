package Inheritance;

public class C implements A, B {
    public void show() {
        A.super.show();
        B.super.show();
        System.out.println("this is Driver method");
    }
}
