package Composition;

public class HumanDriver {
    public static void main(String[] args) {
        Human h = new Human();
        h.b.walk(); // This is called composition
    }
}
