package Constructor;
public class Fruit {
    String name ;
    int price ;
    String color ;
    Fruit (){
        System.out.println("Fruit class");
    }
    Fruit(String name,int price){
        this();
        this.name = name;
        this.price = price;
    }
    Fruit(String name,int price,String color){
        this(name,price);
        this.color = color;
    }
    Fruit(Fruit p){
        this.name = p.name;
        this.color = p.color;
        this.price = p.price;
    }
    public void getDetails(){
        System.out.println("Name is : "+name);
        System.out.println("price is :"+price);
        System.out.println("color is :"+color);
    }
    
}
