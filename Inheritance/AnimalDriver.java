package Inheritance;

public class AnimalDriver {
    public static void main(String[] args) {
        Dog d=new Dog();
        Animal a=d;//upcasting
        a.speak();
        //output aana chahiye can speak parent class but answer aa raha hai child class beacuse run time 
        // me bondng ho raha hai because heap area ko memory locate hota hai run time pe
    }
}
