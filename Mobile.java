public class Mobile {
    String brand;
    double price;
    String color;
    // ?====   No Argument constructor.
    Mobile(){
        System.out.println("initilize the value");
    }
    public void call(){
        System.out.println("Calling");
    }
    public static void main(String[] args) {
        Mobile m=new Mobile();
        m.brand="SAMSUNG S 21 fe ";
        m.price=30000;
        m.color="Oliva";
        System.out.println(" my mobile is "+m.brand +"price is "+m.price +"color is "+m.color);
    }
}
