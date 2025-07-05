package Abstract;

public class Car extends Vahicle {
    
    void show(){
        System.out.println("start with key");
    }

    void display(){
        System.out.println(no_of_tyres );
        
    }

     
    public static void main(String[] args) {
        // Vahicle v = new  Vahicle();
        // we cannot make  object of Vahicle


        Car c = new Car();
        c.show();
        c.no_of_tyres=4;

        Scotter sc = new Scotter();
        sc.show();

    }
}
