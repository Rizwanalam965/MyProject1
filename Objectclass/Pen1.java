package Objectclass;

public class Pen1 {
    String color;
    int price;
    
    Pen1(String color, int price){
        this.color=color;
        this.price=price;

    }
    @Override
    public boolean equals(Object o){
        Pen1 p =(Pen1)o;
        return this.color ==p.color &&this.price ==p.price;
    }

    public static void main(String[] args) {
         Pen1  p1 = new Pen1("black",20);
         Pen1  p2 =new Pen1("black",20);
         System.out.println(p1.equals(p2));

    }

}
