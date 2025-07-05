package Inheritance;

public class Laptop {
    String brand;
    int price;
    Laptop()
    {
        System.out.println("No argument constructor");
    }
    Laptop(int price)
    {
        this();
        this.price=price;
        System.out.println(" one argument constructor");
    }

    Laptop(String brand, int price)
    {
        this(price);
        this.brand=brand;
        this.price=price;
        System.out.println(" Two argument constructor");
    }

    public static void main(String[] args) {
        Laptop L = new Laptop("hp",40000);
        System.out.println(L);
    }
    
}
