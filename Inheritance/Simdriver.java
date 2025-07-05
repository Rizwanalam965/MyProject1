package Inheritance;

public class Simdriver {
    public static void main(String[] args) {
        Airtel a =new Airtel();
        Sim s=a;
        System.out.println(s instanceof Airtel);
        System.out.println(s instanceof Jio);
    }
}