package Objectclass;

public class Mobile {
    String brand;
    int price;
    Mobile(String brand, int price){
        this.brand=brand;
        this.price=price;
    }

    @Override
    public String toString(){
        return "brand :"+brand+"price:"+price;

    }
    @Override
    public boolean equals(Object O){
        Mobile m = (Mobile) O;
        return this.brand == m.brand && this.price==m.price;
     


    }

    public static void main(String[] args) {
        Mobile m1= new Mobile("samsung", 20000);
        Mobile m2= new Mobile("samsung", 20000);
        if(m1.equals(m2));
        {
        System.out.println(m1);
        }
        
        else
        {
            System.out.println("false");
        }
    }
}
