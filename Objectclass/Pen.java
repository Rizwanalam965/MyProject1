package Objectclass;

public class Pen {
    String color;
    int price;

    Pen(String color, int price){
        this.color=color;
        this.price=price;
    }

    public static void main(String[] args) {
        Pen p1 =new Pen("blue",20);
        Pen p2 = new  Pen("blue",200);
        System.out.println(p1==p2);
    }

}
