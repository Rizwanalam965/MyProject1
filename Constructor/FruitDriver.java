package Constructor;
public class FruitDriver {
    public static void main(String[] args) {
        Fruit f1 = new Fruit();
        Fruit f2 = new Fruit();
        Fruit f3 = new Fruit("Apple",33);
        Fruit f4 = new Fruit("Mango",50);
        Fruit f5 = new Fruit("Gauva",60,"light green");

        Fruit f6 = new Fruit(f5); // copy constructor
        f1.getDetails();f2.getDetails();
        f3.getDetails();f4.getDetails();
        f5.getDetails();f6.getDetails();
        
        
    }
    
}
