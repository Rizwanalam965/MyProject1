package Polymorphism;

public class DriverAnimal {
    public static void main(String[] args) {
        Dog d = new Dog();
        Animal a = d;
        a.speak();
    }

}
