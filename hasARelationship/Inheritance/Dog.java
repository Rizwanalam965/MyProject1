package hasARelationship.Inheritance;

public class Dog extends Animal {
    String breed;
    public void bark(){
        System.out.println("barking");
    }
    
    public static void main(String[] args) {
        Dog d=new Dog();
        d.eat();
    }
}
