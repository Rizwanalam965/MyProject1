package Polymorphism.CompileTimePolymorphism;

public class Test {
    
    // ! Method Overloading
    public static void h1 (){
        System.out.println("no argument method");
    }

    public static void h1(char c){
        System.out.println("value of C is "+ c);
    }

    public static void h1(int n){
        System.out.println("value of n is "+ n);
    }
    public static void main(String[] args) {
        h1();
        h1('x');
        h1(12);
    }
}
