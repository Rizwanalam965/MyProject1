package Inheritance;

public class Minicab extends Cab {
    public void mini()
    {
        System.out.println("this is the mini cab");
    }
    public static void main(String[] args) {
        Minicab mc = new Minicab();
        mc.ElectricCab();
        // mc.Prime();
    }
}
