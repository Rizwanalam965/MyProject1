package Polymorphism;

public class test {
    public static void h1() {
        System.out.println("no argument");
    }
    public static void h1(char c) {
        System.out.println("value of character c"+c);
    }

    public static void h1(int n) {
        System.out.println("parameter method");
    }

  public static void main(String[] args) {
    // h1();

    // h1(12);
    h1('a');
  }
}
