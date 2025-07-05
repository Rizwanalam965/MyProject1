package Encapsulation;

public class DemoDriver {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.setName("Rizwan");
        d.setPrice(2000);
        System.out.println(d.getName());
        System.out.println(d.getPrice());

    }
}
