package Inheritance;

public class Spinch extends Vegetable {

    // public void showPrice(){
    // System.out.println(super.price);
    // }
    public void grow() {
        System.out.println("growing");
    }
    public static void main(String[] args) {
        Spinch s = new Spinch();
        s.grow();
        // Vegetable v = s; // upcasting
        // s.showPrice();
    }
}
