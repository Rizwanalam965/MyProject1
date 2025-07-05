public class Laptop {
    String brand;
    int price ;
    Laptop(String brand,int price){
        this.brand=brand;
        this.price=price;
    }
    public static void main(String[] args) {
        Laptop l1=new Laptop("hp", 50000);
        Laptop l2=new Laptop("Dell", 60000);
        Laptop l3=new Laptop("Apple", 70000);
        System.out.println("brand of l1 is = "+l1.brand+" And price of l1is = "+l1.price);
        System.out.println("brand of l2 is=" +l2.brand+"  And price of l1 is = "+l2.price);
        System.out.println("brand of l3 is=" +l3.brand+"  And price of l1 is = "+l3.price);
    }
}
