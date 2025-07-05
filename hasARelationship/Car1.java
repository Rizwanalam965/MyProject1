package hasARelationship;

public class Car1 {
    String brand;
    int price;
    {
        brand="bugatti";
        price=50000;
    }


    public void show(){
        System.out.println("Car1 is Red Color");
    }



    Engine1 e1 = new Engine1();
}
