package PracticsQuestion;

public class Driver {
    public static void main(String[] args) {
        Dog d = new Dog();
        //upcasing
        Animal a = d; 
        a.speak();
        // a.sound();

        // Downcasing
        Dog d1 = (Dog)a;
        d1.speak();
        d1.sound();
        

    }
}
