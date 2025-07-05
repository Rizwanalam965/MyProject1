package Arrays;

public class Car {
    String name;
    String color;
    int price;

    Car(String name,String color, int price){
        this.name=name;
        this.color=color;
        this.price=price;
    }
    @Override
    public String toString(){
        return "Name is : "+name+"\n Color is : " +color+"\n Price is : "+price;
    }
}
