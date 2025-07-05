package Polymorphism.CompileTimePolymorphism;

public class Fan {
    //!Constructor Overloading
    
    String brand;
    int price;
    Fan(){
        System.out.println("no agr constructor");
    }

    Fan(String brand){
        System.out.println("parameterized constructor1");
        this.brand=brand;
    }

    Fan(String brand, int price){
        System.out.println("parameterized constructor2");
        this.brand=brand;
        this.price=price;
    }
    void display1(){
        System.out.println("brand is "+brand);
    }

    void display(){
        System.out.println(" brand is "+brand+" ,price is = " +price);
    }

    public static void main(String[] args) {
        Fan f1 = new Fan();
        Fan f2 = new Fan("Bajaj");
        Fan f3 = new Fan("Orient",2000);
        // System.out.println(f2.brand);
        // System.out.println(f3.brand+f3.price);
        f2.display1();
        f3.display();
    }

}
