package Inheritance;

public class Dog2 extends Animal2 {
    
    public void bark()
    {
        System.out.println("Dog is barking");
    }
    // Here Dog2 constructor is made and also there is no this() statement  then  compiler will add  super() statement.
    // And then super call stmt called the parent class constructor and loaded all the non static member of parent class in the object.
    // And then  inheritance achieved with respect to non static  member.

    public static void main(String[] args) {
        Dog2 d2 = new Dog2();
        d2.eat();
    }
}
