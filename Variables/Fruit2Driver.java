package Variables;

public class Fruit2Driver {
    public static void main(String[] args) {
        System.out.println("This is FruitDriver Class");
        System.out.println("It is Another class Access Fruit2 class Object Reference");
        System.out.println("X is The Object Reference");
        Fruit2 x = new Fruit2();
        System.out.println("Fruit Price is :"+x.price);
        System.out.println("Fruit Weight is :"+x.weight);
    }
}
