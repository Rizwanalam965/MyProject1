package Arrays;

public class CarDriver {
    public static void main(String[] args) {
        Car c1= new Car("Tata","red", 500000);
        Car [] c = {c1,new Car("mg","white",20000), new Car("nano", "green",300000)};
        System.out.println(c1);
        System.out.println(c[0]);
        System.out.println(c[1]);
        System.out.println(c[2]);
        System.out.println(c.length);

    }
}
