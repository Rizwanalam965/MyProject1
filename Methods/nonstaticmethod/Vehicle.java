package Methods.nonstaticmethod;

public class Vehicle {
    public static void main(String[] args) {
        System.out.println("This is the main Method of Vehicle");
        Vehicle v1= new Vehicle();
        v1.drive();
        Laptop l1 = new Laptop();
        l1.musicPlayer();

    }
    void drive(){
        System.out.println("this is drive method");
    }
}
